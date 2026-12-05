package ro.uvt.cafe.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import ro.uvt.cafe.models.Category;
import ro.uvt.cafe.models.CompositeElement;
import ro.uvt.cafe.models.Drink;
import ro.uvt.cafe.models.Element;
import ro.uvt.cafe.models.Ingredient;
import ro.uvt.cafe.models.Instruction;
import ro.uvt.cafe.models.Photo;
import ro.uvt.cafe.models.PrepTime;
import ro.uvt.cafe.models.Step;
import ro.uvt.cafe.persistence.ElementRepository;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import ro.uvt.cafe.persistence.CategoryRepository;
import ro.uvt.cafe.visitors.SummaryVisitor;
import java.util.Optional;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
public class TreeController {

    private final ElementRepository elementRepository;
    private final CategoryRepository categoryRepository;

    public TreeController(ElementRepository elementRepository, CategoryRepository categoryRepository) {
        this.elementRepository = elementRepository;
        this.categoryRepository = categoryRepository;
    }

    @GetMapping("/categories")
    public List<Category> getCategories() {
        return categoryRepository.findAll();
    }
    @PostMapping("/categories")
    public ResponseEntity<Element> addCategory(@RequestBody ElementRequest request) {
        Category category = elementRepository.save(new Category(request.name()));
        return ResponseEntity.status(HttpStatus.CREATED).body(category);
    }

    @PostMapping("/categories/{id}/drinks")
    public ResponseEntity<Element> addDrink(@PathVariable("id") Integer id, @RequestBody ElementRequest request) {
        return addChild(findCategory(id), new Drink(request.name()));
    }

    @PostMapping("/drinks/{id}/steps")
    public ResponseEntity<Element> addStep(@PathVariable("id") Integer id, @RequestBody ElementRequest request) {
        return addChild(findDrink(id), new Step(request.name()));
    }

    @PostMapping("/steps/{id}/instructions")
    public ResponseEntity<Element> addInstruction(@PathVariable("id") Integer id, @RequestBody ElementRequest request) {
        return addChild(findStep(id), new Instruction(request.text()));
    }

    @PostMapping("/steps/{id}/photos")
    public ResponseEntity<Element> addPhoto(@PathVariable("id") Integer id, @RequestBody ElementRequest request) {
        return addChild(findStep(id), new Photo(request.url()));
    }

    @PostMapping("/steps/{id}/ingredients")
    public ResponseEntity<Element> addIngredient(@PathVariable("id") Integer id, @RequestBody ElementRequest request) {
        return addChild(findStep(id), new Ingredient(request.name(), request.ml()));
    }

    @PostMapping("/steps/{id}/prep-times")
    public ResponseEntity<Element> addPrepTime(@PathVariable("id") Integer id, @RequestBody ElementRequest request) {
        return addChild(findStep(id), new PrepTime(request.seconds()));
    }

    private ResponseEntity<Element> addChild(CompositeElement parent, Element child) {
        Element savedChild = elementRepository.save(child);
        parent.add(savedChild);
        elementRepository.save(parent);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedChild);
    }

    private Category findCategory(Integer id) {
        if (elementRepository.findById(id).orElse(null) instanceof Category category) {
            return category;
        }
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Category not found: " + id);
    }

    private Drink findDrink(Integer id) {
        if (elementRepository.findById(id).orElse(null) instanceof Drink drink) {
            return drink;
        }
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Drink not found: " + id);
    }

    private Step findStep(Integer id) {
        if (elementRepository.findById(id).orElse(null) instanceof Step step) {
            return step;
        }
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Step not found: " + id);
    }


    @GetMapping("/summary")
    public SummaryVisitor getSummary() {
        SummaryVisitor visitor = new SummaryVisitor(1);
        for (Category category : categoryRepository.findAll()) {
            category.accept(visitor);
        }
        return visitor;
    }

    @GetMapping("/drinks/{id}/summary")
    public SummaryVisitor getDrinkSummary(@PathVariable("id") Integer id,
                                          @RequestParam(value = "portions", defaultValue = "1") int portions) {
        if (portions < 1) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Portions must be at least 1");
        }
        SummaryVisitor visitor = new SummaryVisitor(portions);
        findDrink(id).accept(visitor);
        return visitor;
    }


    @GetMapping("/drinks/{id}")
    public Drink getDrink(@PathVariable("id") Integer id) {
        return findDrink(id);
    }
    @DeleteMapping("/elements/{id}")
    public ResponseEntity<Void> deleteElement(@PathVariable("id") Integer id) {
        Element element = elementRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Element not found: " + id));
        Optional<CompositeElement> parent = elementRepository.findParentOf(id);
        if (parent.isPresent()) {
            parent.get().getChildren().remove(element);
            elementRepository.save(parent.get());
        } else {
            elementRepository.delete(element);
        }
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/elements/{id}")
    public Element updateElement(@PathVariable("id") Integer id, @RequestBody ElementRequest request) {
        Element element = elementRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Element not found: " + id));
        if (element instanceof CompositeElement composite) {
            composite.setName(request.name());
        } else if (element instanceof Ingredient ingredient) {
            ingredient.setName(request.name());
            ingredient.setMl(request.ml());
        } else if (element instanceof Instruction instruction) {
            instruction.setText(request.text());
        } else if (element instanceof Photo photo) {
            photo.setUrl(request.url());
        } else if (element instanceof PrepTime prepTime) {
            prepTime.setSeconds(request.seconds());
        }
        return elementRepository.save(element);
    }
}
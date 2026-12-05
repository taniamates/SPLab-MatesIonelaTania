package ro.uvt.cafe.visitors;

import ro.uvt.cafe.models.Category;
import ro.uvt.cafe.models.Drink;
import ro.uvt.cafe.models.Ingredient;
import ro.uvt.cafe.models.Instruction;
import ro.uvt.cafe.models.Photo;
import ro.uvt.cafe.models.PrepTime;
import ro.uvt.cafe.models.Step;

public interface Visitor {
    void visit(Category category);
    void visit(Drink drink);
    void visit(Step step);
    void visit(Instruction instruction);
    void visit(Photo photo);
    void visit(Ingredient ingredient);
    void visit(PrepTime prepTime);
}
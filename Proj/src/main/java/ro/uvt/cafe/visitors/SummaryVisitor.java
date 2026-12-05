package ro.uvt.cafe.visitors;

import ro.uvt.cafe.models.Category;
import ro.uvt.cafe.models.Drink;
import ro.uvt.cafe.models.Ingredient;
import ro.uvt.cafe.models.Instruction;
import ro.uvt.cafe.models.Photo;
import ro.uvt.cafe.models.PrepTime;
import ro.uvt.cafe.models.Step;

public class SummaryVisitor implements Visitor {

    private int drinks;
    private int steps;
    private int totalMl;
    private int totalSeconds;

    @Override
    public void visit(Category category) {
    }

    @Override
    public void visit(Drink drink) {
        drinks++;
    }

    @Override
    public void visit(Step step) {
        steps++;
    }

    @Override
    public void visit(Instruction instruction) {
    }

    @Override
    public void visit(Photo photo) {
    }

    @Override
    public void visit(Ingredient ingredient) {
        if (ingredient.getMl() != null) {
            totalMl += ingredient.getMl() * portions;
        }
    }

    @Override
    public void visit(PrepTime prepTime) {
        if (prepTime.getSeconds() != null) {
            totalSeconds += prepTime.getSeconds();
        }
    }

    public int getDrinks() {
        return drinks;
    }

    public int getSteps() {
        return steps;
    }

    public int getTotalMl() {
        return totalMl;
    }

    public int getTotalSeconds() {
        return totalSeconds;
    }
    private final int portions;

    public SummaryVisitor(int portions) {
        this.portions = portions;
    }
}
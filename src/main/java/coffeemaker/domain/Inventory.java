package coffeemaker.domain;

import coffeemaker.exceptions.InventoryException;

public class Inventory {
  private int coffee;
  private int milk;
  private int sugar;
  private int chocolate;

  public Inventory() {
    setCoffee(15);
    setMilk(15);
    setSugar(15);
    setChocolate(15);
  }

  public int getCoffee() {
    return coffee;
  }

  public void setCoffee(int coffee) throws InventoryException {
    if (coffee >= 0) {
      this.coffee = coffee;
    } else {
      throw new InventoryException("Units of coffee must be a positive integer");
    }
  }

  public void addCoffee(String coffee) throws InventoryException {
    int amtCoffee = 0;
    try {
      amtCoffee = Integer.parseInt(coffee);
    } catch (NumberFormatException e) {
      throw new InventoryException("Units of coffee must be a positive integer");
    }
    if (amtCoffee >= 0) {
      this.coffee += amtCoffee;
    } else {
      throw new InventoryException("Units of coffee must be a positive integer");
    }
  }

  public int getMilk() {
    return milk;
  }

  public void setMilk(int milk) throws InventoryException {
    if (milk >= 0) {
      this.milk = milk;
    } else {
      throw new InventoryException("Units of milk must be a positive integer");
    }
  }

  public void addMilk(String milk) throws InventoryException {
    int amtMilk = 0;
    try {
      amtMilk = Integer.parseInt(milk);
    } catch (NumberFormatException e) {
      throw new InventoryException("Units of milk must be a positive integer");
    }
    if (amtMilk >= 0) {
      this.milk += amtMilk;
    } else {
      throw new InventoryException("Units of milk must be a positive integer");
    }
  }

  public int getSugar() {
    return sugar;
  }

  public void setSugar(int sugar) throws InventoryException {
    if (sugar >= 0) {
      this.sugar = sugar;
    } else {
      throw new InventoryException("Units of sugar must be a positive integer");
    }
  }

  public void addSugar(String sugar) throws InventoryException {
    int amtSugar = 0;
    try {
      amtSugar = Integer.parseInt(sugar);
    } catch (NumberFormatException e) {
      throw new InventoryException("Units of sugar must be a positive integer");
    }
    if (amtSugar >= 0) {
      this.sugar += amtSugar;
    } else {
      throw new InventoryException("Units of sugar must be a positive integer");
    }
  }

  public int getChocolate() {
    return chocolate;
  }

  public void setChocolate(int chocolate) throws InventoryException {
    if (chocolate >= 0) {
      this.chocolate = chocolate;
    } else {
      throw new InventoryException("Units of chocolate must be a positive integer");
    }
  }

  public void addChocolate(String chocolate) throws InventoryException {
    int amtChocolate = 0;
    try {
      amtChocolate = Integer.parseInt(chocolate);
    } catch (NumberFormatException e) {
      throw new InventoryException("Units of chocolate must be a positive integer");
    }
    if (amtChocolate >= 0) {
      this.chocolate += amtChocolate;
    } else {
      throw new InventoryException("Units of chocolate must be a positive integer");
    }
  }

  protected boolean enoughIngredients(Recipe r) {
    boolean isEnough = true;
    if (this.coffee < r.getAmtCoffee()) {
      isEnough = false;
    }
    if (this.milk < r.getAmtMilk()) {
      isEnough = false;
    }
    if (this.sugar < r.getAmtSugar()) {
      isEnough = false;
    }
    if (this.chocolate < r.getAmtChocolate()) {
      isEnough = false;
    }
    return isEnough;
  }

  public boolean useIngredients(Recipe r) {
    if (enoughIngredients(r)) {
      this.coffee -= r.getAmtCoffee();
      this.milk -= r.getAmtMilk();
      this.sugar -= r.getAmtSugar();
      this.chocolate -= r.getAmtChocolate();
      return true;
    } else {
      return false;
    }
  }

  public String toString() {
    StringBuffer buf = new StringBuffer();
    buf.append("Coffee: ");
    buf.append(getCoffee());
    buf.append("\n");
    buf.append("Milk: ");
    buf.append(getMilk());
    buf.append("\n");
    buf.append("Sugar: ");
    buf.append(getSugar());
    buf.append("\n");
    buf.append("Chocolate: ");
    buf.append(getChocolate());
    buf.append("\n");
    return buf.toString();
  }

}

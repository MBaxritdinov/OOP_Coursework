package model;

public abstract class Mouse extends Product {
    private MouseType type;

    public Mouse(String name, String description, double basePrice,MouseType type){
        super(name, description, basePrice);
        this.type = type;
    }

    public MouseType getType(){
        return type;
    }
}

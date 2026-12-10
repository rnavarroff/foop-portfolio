public class Uniform extends CoopItem{
    private String size;
    
    public Uniform(String name, double price, String size){
        super(name, price);
        this.size = size;
    }
    
    public String getSize(){
        return size;
    }
    
    
    public void setSize(String size){
        switch (size){
            case "S":
                this.size = size;
                break;
            case "M":
                this.size = size;
                break;
            case "L":
                this.size = size;
                break;
            case "XL":
                this.size = size;
                break;
            default:
                System.out.println("Invalid size: " + size + ". Only S, M, L, or XL is allowed.");
        }
        
    } 
    
    
    @Override
    public void showInfo(){
        super.showInfo();
        System.out.printf("Size: %s%n", size);
    }
    
}


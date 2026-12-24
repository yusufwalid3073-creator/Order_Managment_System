package products;

public class FragileProduct extends Product{
   private final double  packagingFee;
   public FragileProduct(String id, String name,int basePrice,double packagingFee){
       super(id,name,basePrice);
       if (packagingFee<=0){
           throw new IllegalArgumentException("Packaging Fee must be positive");
       }
       this.packagingFee=packagingFee;
   }

    public double getPackagingFee() {
        return packagingFee;
    }
    @Override
    public double calculateItemTotal(int quantity){
       validateQuantity(quantity);
       return (getBasePrice()+packagingFee)*quantity;
    }
    @Override
    public String getPricingNote(){
       return "+ "+packagingFee+" packaging fee per unit";
    }
}

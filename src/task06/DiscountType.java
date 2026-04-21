package task06;

import java.math.BigDecimal;
import java.math.RoundingMode;

public enum DiscountType {
    NONE(0),
    SALE_5(5),
    SALE_10(10),
    SALE_15(15),
    CLEARANCE_20(20),
    CLEARANCE_30(30),
    CLEARANCE_50(50),
    LIQUIDATION_70(70);

        private final int discountPercent;

        DiscountType(int discountPercent) {
            this.discountPercent = discountPercent;
        }

        public int getDiscountPercent(){
            return  discountPercent;
        }
    public BigDecimal applyDiscount(BigDecimal price){
            if(discountPercent == 0){
                return price;
            } else if(discountPercent > 0) {
            BigDecimal percent = BigDecimal.valueOf(discountPercent);
            BigDecimal multiplier = BigDecimal.ONE.subtract(
                    percent.divide(new BigDecimal("100"),
                            2, RoundingMode.HALF_UP));
            return price.multiply(multiplier);
        }
        return price;

    }

    @Override
    public String toString() {
        if (discountPercent == 0) {
            return "No discount";
        }
        return  "-" + discountPercent + "% ";
    }
}





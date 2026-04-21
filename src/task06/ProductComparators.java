package task06;

import java.util.Comparator;

public class ProductComparators {
    public static Comparator<Product> byName() {
        return (p1, p2) -> p1.getName().compareToIgnoreCase(p2.getName());


    }
    public static Comparator<Product> byCode(){
        return (p1, p2) -> p1.getCode().compareTo(p2.getCode());
    }

    public static Comparator<Product> byPriceAscending() {
        return (p1, p2) -> p1.getPriceAfterDiscount().compareTo(p2.getPriceAfterDiscount());
    }

    public static Comparator<Product> byPriceDescending() {
        return (p1, p2) -> p2.getPriceAfterDiscount().compareTo(p1.getPriceAfterDiscount());
    }


    public static Comparator<Product> byCategoryAndPrice(){
        return (p1, p2) -> {
            int result = p1.getCategory().compareTo(p2.getCategory());

            if(result != 0) {
                return result;
            }
            return p1.getPriceAfterDiscount().compareTo(p2.getPriceAfterDiscount());
        };
    }

    public static Comparator<Product> byStockQuantity(){
        return (p1, p2) -> Integer.compare(p2.getStockQuantity(), p1.getStockQuantity());
    }

    public static Comparator<Product> byProfit() {
        return (p1, p2) -> p2.calculatePotentialProfit().compareTo(p1.calculatePotentialProfit());
    }

    public static Comparator<Product> byManufacturer(){
        return (p1, p2) -> {
            int result = p1.getManufacturer().compareToIgnoreCase(p2.getManufacturer());
            if(result != 0){
                return result;
            }
            return p1.getName().compareTo(p2.getName());
        };
    }

    public static Comparator<Product> byRating(){
        return (p1, p2) -> {
            int result = Double.compare(p2.getRating(), p1.getRating());

            if(result != 0) {
                return result;
            }
            return Integer.compare(p2.getReviewCount(), p1.getReviewCount());

        };
    }

    public static Comparator<Product> byDaysInStock(){
        return (p1, p2) -> Integer.compare(p2.getDaysInStock(), p1.getDaysInStock());
    }

    public static Comparator<Product> byStatus() {
        return (p1, p2) -> {
            int result = p1.getStatus().compareTo(p2.getStatus());
            if(result != 0) return result;

            return Integer.compare(p1.getStockQuantity(), p2.getStockQuantity());
        };
    }

    public static Comparator<Product> multiCriteria() {
        return (p1, p2) -> {
            int result = p1.getCategory().compareTo(p2.getCategory());
            if(result != 0) return result;

            int result2 = Double.compare(p2.getRating(),p1.getRating());
            if(result2 != 0) return result2;

            int result3 = p1.getPriceAfterDiscount().compareTo(p2.getPriceAfterDiscount());
            if(result3 != 0) return result3;

            return p1.getName().compareToIgnoreCase(p2.getName());
        };
    }



}

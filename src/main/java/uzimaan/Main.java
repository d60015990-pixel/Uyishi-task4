package uzimaan;

import java.util.ArrayList;

public class Main {
    static void main() {

        ArrayList<String> product = new ArrayList<>();

        product.add("Phone");
        product.add("Phone 4");
        product.add("Phone 3");
        product.add("laptop");

        if (product.contains("Phone")){
            product.set(product.indexOf("Phone"),"iPhone 15");
        }

        product.remove("Laptop");

    }
}

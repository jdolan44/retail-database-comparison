package edu.scranton.ui.line_item;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import edu.scranton.entity.Product;
import edu.scranton.service.Service;
import edu.scranton.ui.EntityDisplay;
import edu.scranton.ui.NumberedCatalogPrompt;
import edu.scranton.ui.PromptDialogs;

public final class ProductIdPrompt {

    private ProductIdPrompt() {
    }

    public static Optional<String> readExistingProductId(Service service, Scanner scanner) {
        List<Product> products = service.getAllProducts();
        PromptDialogs.subheading("Products");
        Optional<Product> selectedProduct = NumberedCatalogPrompt.readChoice(
                scanner,
                products,
                EntityDisplay::product,
                "(No products.)",
                "Product number");
        return selectedProduct.map(Product::getId);
    }
}

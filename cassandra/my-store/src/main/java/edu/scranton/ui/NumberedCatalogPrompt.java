package edu.scranton.ui;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import java.util.function.Function;

import edu.scranton.ui.menu.views.MenuInput;

public final class NumberedCatalogPrompt {

    private NumberedCatalogPrompt() {
    }

    public static <T> Optional<T> readChoice(
            Scanner scanner,
            List<T> items,
            Function<T, String> label,
            String emptyMessage,
            String selectionPrompt) {
        if (items == null || items.isEmpty()) {
            System.out.println(emptyMessage);
            return Optional.empty();
        }
        MenuInput.printNumberedList(items, label);
        return MenuInput.readOptionalIndex(scanner, items.size(), selectionPrompt)
                .map(index -> items.get(index - 1));
    }
}

package com.bookshop.solid.lsp;

import java.math.BigDecimal;

/** A download -- purchasable, honours the contract fully. */
public record Ebook(String title, BigDecimal price, int sizeMb) implements Purchasable {
}

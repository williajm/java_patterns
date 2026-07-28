package com.bookshop.behavioral.templatemethod;

import com.bookshop.domain.Book;
import java.math.BigDecimal;

/** CSV variant: supplies only the formatting steps, inherits the algorithm. */
public class CsvSalesReport extends SalesReport {

    @Override
    protected String header() {
        return "title,author,price\n";
    }

    @Override
    protected String line(Book sale) {
        return sale.title() + "," + sale.author() + "," + sale.price() + "\n";
    }

    @Override
    protected String footer(BigDecimal total) {
        return "total,," + total + "\n";
    }
}

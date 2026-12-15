package it.unibo.mvc;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * A simple implementation of the {@link Controller} interface.
 */
public final class SimpleController implements Controller {
    private String nextToBePrinted;
    private final List<String> printedStringHistory;

    SimpleController() {
        this.nextToBePrinted = null;
        this.printedStringHistory = new ArrayList<>();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void setNextStringToPrint(final String next) {
        this.nextToBePrinted = Objects.requireNonNull(next);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getNextStringToPrint() {
        return this.nextToBePrinted;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<String> getPrintedStringsHistory() {
        return new ArrayList<>(this.printedStringHistory);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void printNextString() {
        if (Objects.isNull(this.nextToBePrinted)) {
            throw new IllegalStateException("No string has been set to print");
        }
        printedStringHistory.add(this.nextToBePrinted);
        IO.println(this.nextToBePrinted);
    }

}

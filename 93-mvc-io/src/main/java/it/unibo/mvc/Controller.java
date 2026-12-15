package it.unibo.mvc;

import java.util.List;

/**
 * This interface represents a controller in the MVC pattern,
 * responsible for managing the flow of data between the model and the view.
 */
public interface Controller {

    /**
     * summary.
     *
     * @param next summary.
     */
    void setNextStringToPrint(String next);

    /**
     * summary.
     *
     * @return summary.
     */
    String getNextStringToPrint();

    /**
     * summary.
     *
     * @return summary.
     */
    List<String> getPrintedStringsHistory();

    /**
     * summary.
     */
    void printNextString();
}

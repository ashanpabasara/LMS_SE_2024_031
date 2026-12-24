
package lms.model;

import lms.exception.ItemNotAvailableException;

/**
 * LibraryItem - Week 4 version.
 *
 * 1. Implements the Loanable interface.
 * 2. calculateLateFee() is abstract.
 * 3. Stores borrower information.
 */
public abstract class LibraryItem implements Loanable {

    private String id;
    private String title;
    private boolean isBorrowed;
    private Member borrower;

    public LibraryItem(String id, String title) {
        setId(id);
        setTitle(title);
        this.isBorrowed = false;
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public boolean isBorrowed() {
        return isBorrowed;
    }

    public Member getBorrower() {
        return borrower;
    }

    // Setters
    public void setId(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Id cannot be blank");
        }
        this.id = id;
    }

    public void setTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title cannot be blank");
        }
        this.title = title;
    }

    // Loanable contract

    @Override
    public void loan(Member member) throws ItemNotAvailableException {

        if (isBorrowed) {
            throw new ItemNotAvailableException(title + " is already on loan.");

        } else if (member.getBorrowedCount() >= member.getMaxBorrowLimit()) {
            throw new ItemNotAvailableException(
                    member.getName() + " has reached the limit of "
                            + member.getMaxBorrowLimit() + " items."
            );

        } else {
            isBorrowed = true;
            borrower = member;
            member.incrementBorrowedCount();
        }
    }

    @Override
    public void returnItem() throws ItemNotAvailableException {

        if (!isBorrowed) {
            throw new ItemNotAvailableException(title + " is not on loan.");
        }

        isBorrowed = false;
        borrower.decrementBorrowedCount();
        borrower = null;
    }

    // Each subclass must define its own late-fee rule.
    public abstract double calculateLateFee(int daysLate);

    @Override
    public String toString() {
        return getClass().getSimpleName()
                + "{id='" + id
                + "', title='" + title
                + "', borrowed=" + isBorrowed + "}";
    }
}

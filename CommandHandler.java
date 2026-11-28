import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class CommandHandler {
    private final Library library;

    public CommandHandler(Library library) {
        this.library = library;
    }

    public List<String> execute(String line) throws LibraryException {
        if (line == null || line.trim().isEmpty()) {
            return Collections.emptyList();
        }

        String[] parts = line.split("\\|", -1);
        String command = parts[0].trim();

        switch (command) {
            case "ADD_BOOK":
                library.addBook(parts[1], parts[2], parts[3]);
                return List.of("OK");

            case "ADD_MAGAZINE":
                library.addMagazine(parts[1], parts[2], parts[3]);
                return List.of("OK");

            case "ADD_REFERENCE":
                library.addReferenceBook(parts[1], parts[2], parts[3]);
                return List.of("OK");

            case "ADD_MEMBER":
                library.addMember(parts[1], parts[2], parts[3]);
                return List.of("OK");

            case "BORROW": {
                int dueDay = library.borrow(parts[1], parts[2]);
                return List.of("OK due on day " + dueDay);
            }

            case "RETURN": {
                ReturnResult res = library.returnItem(parts[1]);
                if (res.isReissued()) {
                    return List.of("OK fine " + res.getFine() + ", issued to " + res.getReissuedMemberId() + " due on day " + res.getReissuedDueDay());
                } else {
                    return List.of("OK fine " + res.getFine());
                }
            }

            case "ADVANCE": {
                int days = Integer.parseInt(parts[1]);
                library.advance(days);
                return List.of("OK today is day " + library.getToday());
            }

            case "RESERVE": {
                library.reserve(parts[1], parts[2]);
                return List.of("OK reserved");
            }

            case "SEARCH": {
                List<LibraryItem> results = library.search(parts[1]);
                if (results.isEmpty()) {
                    return List.of("NONE");
                }
                List<String> output = new ArrayList<>();
                for (LibraryItem item : results) {
                    output.add(item.getId() + "|" + item.getType() + "|" + item.getTitle());
                }
                return output;
            }

            case "LOANS": {
                List<Loan> loans = library.getLoansOf(parts[1]);
                if (loans.isEmpty()) {
                    return List.of("NONE");
                }
                List<String> output = new ArrayList<>();
                for (Loan loan : loans) {
                    output.add(loan.getItem().getId() + "|" + loan.getItem().getTitle() + "|" + loan.getDueDay());
                }
                return output;
            }

            case "OVERDUE": {
                List<Loan> overdue = library.getOverdueLoans();
                if (overdue.isEmpty()) {
                    return List.of("NONE");
                }
                List<String> output = new ArrayList<>();
                int today = library.getToday();
                for (Loan loan : overdue) {
                    output.add(loan.getItem().getId() + "|" + loan.getMember().getId() + "|" + loan.daysLate(today) + "|" + loan.calculateFine(today));
                }
                return output;
            }

            case "INVENTORY": {
                Collection<LibraryItem> allItems = library.getAllItems();
                if (allItems.isEmpty()) {
                    return List.of("NONE");
                }
                List<String> output = new ArrayList<>();
                for (LibraryItem item : allItems) {
                    Loan loan = library.getLoanForItem(item.getId());
                    String status;
                    if (loan != null) {
                        status = "ON_LOAN|" + loan.getMember().getId();
                    } else if (!item.isBorrowable()) {
                        status = "NOT_BORROWABLE";
                    } else {
                        status = "AVAILABLE";
                    }
                    output.add(item.getId() + "|" + item.getType() + "|" + status);
                }
                return output;
            }

            default:
                throw new UnsupportedOperationException("Unknown command: " + command);
        }
    }
}

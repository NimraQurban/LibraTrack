package com.libratrack.repository;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.libratrack.model.Book;
import com.libratrack.model.Faculty;
import com.libratrack.model.Loan;
import com.libratrack.model.Person;
import com.libratrack.model.Staff;
import com.libratrack.model.Student;

public class CsvLoanRepository implements LoanRepository {

    private static final int CSV_FIELD_COUNT = 17;

    private final List<Loan> loans = new ArrayList<>();
    private final Path filePath;

    public CsvLoanRepository() {
        this(Paths.get("data", "loans.csv"));
    }

    public CsvLoanRepository(Path filePath) {
        this.filePath = filePath;
        loadLoans();
    }

    @Override
    public void addLoan(Loan loan) {
        loans.add(loan);
        saveLoans();
    }

    @Override
    public Optional<Loan> findLoanById(String loanId) {
        return loans.stream()
                .filter(loan -> loan.getLoanId().equals(loanId))
                .findFirst();
    }

    @Override
    public List<Loan> getAllLoans() {
        return new ArrayList<>(loans);
    }

    @Override
    public void updateLoan(Loan updatedLoan) {
        for (int i = 0; i < loans.size(); i++) {
            if (loans.get(i).getLoanId()
                    .equals(updatedLoan.getLoanId())) {
                loans.set(i, updatedLoan);
                saveLoans();
                return;
            }
        }
    }

    @Override
    public List<Loan> getActiveLoans() {
        return loans.stream()
                .filter(loan -> !loan.isReturned())
                .toList();
    }

    private void saveLoans() {
        try {
            Files.createDirectories(filePath.getParent());

            List<String> lines = new ArrayList<>();

            for (Loan loan : loans) {
                Book book = loan.getBook();
                Person person = loan.getBorrower();

                String type;
                String extra1;
                String extra2;

                if (person instanceof Student student) {
                    type = "Student";
                    extra1 = student.getRollNumber();
                    extra2 = student.getDepartment();
                } else if (person instanceof Faculty faculty) {
                    type = "Faculty";
                    extra1 = faculty.getEmployeeId();
                    extra2 = faculty.getDesignation();
                } else if (person instanceof Staff staff) {
                    type = "Staff";
                    extra1 = staff.getStaffId();
                    extra2 = staff.getDepartment();
                } else {
                    throw new IllegalArgumentException(
                            "Unsupported borrower type.");
                }

                lines.add(
                    csv(loan.getLoanId()) + ","
                    + csv(book.getBookId()) + ","
                    + csv(book.getTitle()) + ","
                    + csv(book.getAuthor()) + ","
                    + csv(book.getIsbn()) + ","
                    + csv(book.getCategory()) + ","
                    + book.isAvailable() + ","
                    + csv(type) + ","
                    + csv(person.getPersonId()) + ","
                    + csv(person.getName()) + ","
                    + csv(person.getEmail()) + ","
                    + csv(person.getPhone()) + ","
                    + csv(extra1) + ","
                    + csv(extra2) + ","
                    + loan.getIssueDate() + ","
                    + loan.getDueDate() + ","
                    + (loan.getReturnDate() == null
                            ? "" : loan.getReturnDate())
                );
            }

            Files.write(filePath, lines, StandardCharsets.UTF_8);

        } catch (IOException e) {
            throw new IllegalStateException(
                    "Unable to save loans CSV file.", e);
        }
    }

    private void loadLoans() {
        if (!Files.exists(filePath)) {
            return;
        }

        try {
            for (String line : Files.readAllLines(
                    filePath, StandardCharsets.UTF_8)) {

                String[] data = line.split(
                        ",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)", -1);

                if (data.length != CSV_FIELD_COUNT) {
                    continue;
                }

                Book book = new Book(
                        uncsv(data[1]),
                        uncsv(data[2]),
                        uncsv(data[3]),
                        uncsv(data[4]),
                        uncsv(data[5])
                );

                book.setAvailable(
                        Boolean.parseBoolean(data[6]));

                String type = uncsv(data[7]);
                String id = uncsv(data[8]);
                String name = uncsv(data[9]);
                String email = uncsv(data[10]);
                String phone = uncsv(data[11]);
                String extra1 = uncsv(data[12]);
                String extra2 = uncsv(data[13]);

                Person person;

                switch (type) {
                    case "Student":
                        person = new Student(
                                id, name, email, phone,
                                extra1, extra2);
                        break;

                    case "Faculty":
                        person = new Faculty(
                                id, name, email, phone,
                                extra1, extra2);
                        break;

                    case "Staff":
                        person = new Staff(
                                id, name, email, phone,
                                extra1, extra2);
                        break;

                    default:
                        continue;
                }

                Loan loan = new Loan(
                        uncsv(data[0]),
                        book,
                        person,
                        LocalDate.parse(data[14]),
                        LocalDate.parse(data[15])
                );

                if (!data[16].isBlank()) {
                    loan.setReturnDate(
                            LocalDate.parse(data[16]));
                }

                loans.add(loan);
            }

        } catch (IOException e) {
            throw new IllegalStateException(
                    "Unable to load loans CSV file.", e);
        }
    }

    private String csv(String value) {
        String safeValue = value == null ? "" : value;
        return "\"" + safeValue.replace("\"", "\"\"") + "\"";
    }

    private String uncsv(String value) {
        if (value.startsWith("\"") && value.endsWith("\"")) {
            return value.substring(1, value.length() - 1)
                    .replace("\"\"", "\"");
        }
        return value;
    }
}

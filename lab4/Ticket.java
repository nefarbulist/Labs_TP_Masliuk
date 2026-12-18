package lab4;

class Ticket {
    String name;
    boolean student;
    boolean paid;
    boolean used;

    Ticket(String name, boolean student, boolean paid) {
        this.name = name;
        this.student = student;
        this.paid = paid;
    }
}

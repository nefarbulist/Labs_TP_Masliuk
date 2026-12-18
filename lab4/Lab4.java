package lab4;

public class Lab4 {
    public static void main(String[] args) {
        Ticket anna = new Ticket("Аня", true, true);
        Ticket maks = new Ticket("Макс", false, false);
        Ticket ira = new Ticket("Ира", false, true);
        Guests guests = new Guests(anna, maks, ira);
        Check gate = new Payment(new FirstVisit(null));

        // Аня прикладывает один и тот же билет дважды
        Ticket[] queue = {anna, maks, anna, ira};
        for (Ticket ticket : queue) {
            if (gate.allow(ticket)) {
                ticket.used = true;
                System.out.println(ticket.name + " проходит");
            }
        }

        Price regular = new Regular();
        Price student = new Student();
        int base = 600;
        int sum = 0;

        for (Ticket guest : guests) {
            Price rate = guest.student ? student : regular;
            int price = rate.cost(base);
            sum += price;
            System.out.println(guest.name + " — " + price + " руб.");
        }
        System.out.println("Итого за вход " + sum + " руб.");
    }
}

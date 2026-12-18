package lab4;

abstract class Check {
    private Check next;

    Check(Check next) {
        this.next = next;
    }

    abstract String error(Ticket ticket);

    boolean allow(Ticket ticket) {
        String reason = error(ticket);
        if (reason != null) {
            System.out.println(ticket.name + " — " + reason);
            return false;
        }
        return next == null || next.allow(ticket);
    }
}

class Payment extends Check {
    Payment(Check next) {
        super(next);
    }

    String error(Ticket ticket) {
        if (!ticket.paid)
            return "билет не оплачен";
        return null;
    }
}

class FirstVisit extends Check {
    FirstVisit(Check next) {
        super(next);
    }

    String error(Ticket ticket) {
        if (ticket.used)
            return "по этому билету уже прошли";
        return null;
    }
}

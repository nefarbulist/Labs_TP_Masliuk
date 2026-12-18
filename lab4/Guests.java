package lab4;

import java.util.Iterator;
import java.util.NoSuchElementException;

class Guests implements Iterable<Ticket> {
    private Ticket[] tickets;

    Guests(Ticket... tickets) {
        this.tickets = tickets;
    }

    public Iterator<Ticket> iterator() {
        return new GuestIterator();
    }

    private class GuestIterator implements Iterator<Ticket> {
        private int pos;

        public boolean hasNext() {
            // В списке гостей нужны только те, кто уже вошёл
            while (pos < tickets.length && !tickets[pos].used)
                pos++;
            return pos < tickets.length;
        }

        public Ticket next() {
            if (!hasNext())
                throw new NoSuchElementException();
            return tickets[pos++];
        }
    }
}

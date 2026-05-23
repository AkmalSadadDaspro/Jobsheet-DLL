public class DoubleLinkedListsMain {

    public static void main(String[] args) {

        System.out.println("==============================");
        System.out.println("   EXPERIMENT 1");
        System.out.println("==============================");

        DoubleLinkedLists dll = new DoubleLinkedLists();

        dll.print();

        dll.addFirst(new Student("111", "Anton", "TI-1I", 3.57));
        dll.print();

        dll.addLast(new Student("112", "Prabowo", "TI-1I", 3.7));
        dll.print();

        dll.addFirst(new Student("113", "Herco", "TI-1I", 3.89));
        dll.print();

        dll.insertAfter("111", new Student("114", "Rizki", "TI-1I", 3.8));
        dll.print();

        dll.insertAfter("112", new Student("115", "Hanzel", "TI-1I", 3.6));
        dll.print();

        dll.insertAfter("120", new Student("116", "Eiyu", "TI-1I", 3.4));
        dll.print();

        System.out.println("==============================");
        System.out.println("   EXPERIMENT 2");
        System.out.println("==============================");

        dll.removeFirst();
        dll.print();

        dll.removeLast();
        dll.print();

        dll.remove(1);
        dll.print();

        System.out.println("==============================");
        System.out.println("   ASSIGNMENT");
        System.out.println("==============================");

        DoubleLinkedLists dll2 = new DoubleLinkedLists();
        dll2.addLast(new Student("201", "Prabowo",  "TI-2A", 3.50));
        dll2.addLast(new Student("202", "Megawati", "TI-2A", 3.75));
        dll2.addLast(new Student("203", "Soekarno", "TI-2A", 3.90));
        dll2.addLast(new Student("204", "Jokowi",   "TI-2A", 3.65));

        System.out.println("--- Data awal ---");
        dll2.print();

        System.out.println("--- Setelah add() di index 2 ---");
        dll2.add(new Student("205", "Habibie", "TI-2A", 3.95), 2);
        dll2.print();

        System.out.println("--- Setelah removeAfter() nim 202 ---");
        dll2.removeAfter("202");
        dll2.print();

        System.out.println("--- getFirst() ---");
        dll2.getFirst().print();

        System.out.println("--- getLast() ---");
        dll2.getLast().print();

        System.out.println("--- getIndex(1) ---");
        dll2.getIndex(1).print();

        System.out.println("--- getSize() ---");
        System.out.println("Size: " + dll2.getSize());

        System.out.println("--- indexOf() ---");
        System.out.println("Index of 203: " + dll2.indexOf("203"));
        System.out.println("Index of 999: " + dll2.indexOf("999"));
    }
}
class BrokenLibraryMember {
    static String name;
    static String memberId;
    static int booksIssued;

    BrokenLibraryMember(String name, String memberId, int booksIssued) {
        BrokenLibraryMember.name = name;
        BrokenLibraryMember.memberId = memberId;
        BrokenLibraryMember.booksIssued = booksIssued;
    }
}

class LibraryMember {
    String name;
    String memberId;
    int booksIssued;

    static String libraryName = "City Library";
    static int memberCount = 1000;

    LibraryMember(String name, int booksIssued) {
        this.name = name;
        this.booksIssued = booksIssued;
        memberCount++;
        this.memberId = "LM-" + memberCount;
    }

    void printMemberCard() {
        System.out.println(name + " | " + memberId);
    }

    static void printTotalMembers() {
        System.out.println("Total members: " + (memberCount - 1000));
    }
}

public class F4_LibraryMember {
    public static void main(String[] args) {

        // Broken version:
        // name, memberId and booksIssued are static,
        // so all objects share the same values.
        BrokenLibraryMember a =
                new BrokenLibraryMember("Aditi", "LM-1001", 2);

        BrokenLibraryMember b =
                new BrokenLibraryMember("Rohan", "LM-1002", 3);

        System.out.println("Broken version:");
        System.out.println(a.name);
        System.out.println(b.name);

        // Fixed version:
        // name, memberId and booksIssued are instance fields
        // because each member needs independent data.
        LibraryMember m1 = new LibraryMember("Aditi", 2);
        LibraryMember m2 = new LibraryMember("Rohan", 3);

        System.out.println("Fixed version:");
        m1.printMemberCard();
        m2.printMemberCard();

        LibraryMember.printTotalMembers();
    }
}
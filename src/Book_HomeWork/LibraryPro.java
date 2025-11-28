package Book_HomeWork;

import java.util.Scanner;

public class LibraryPro {


    private static final int CAPACITY = 200;
    private static final Book[] library = new Book[CAPACITY];
    private static int count = 0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int menu;

        System.out.println("=====================================");
        System.out.println("       도서관 통합 관리 시스템");
        System.out.println("=====================================");

        do {
            printMenu();
            System.out.print("선택 > ");
            while (!sc.hasNextInt()) { sc.next(); System.out.print("숫자를 입력하세요 > "); }
            menu = sc.nextInt(); sc.nextLine(); // 개행 제거

            switch (menu) {
                case 1 -> addBook(sc);
                case 2 -> printAll();
                case 3 -> borrowBook(sc);
                case 4 -> returnBook(sc);
                case 5 -> compareBooks(sc);
                case 6 -> printByType(sc);
                case 99 -> System.out.println("도서관 시스템을 종료합니다.");
                default -> System.out.println("올바른 메뉴를 선택하세요.");
            }
            System.out.println();
        } while (menu != 99);

        sc.close();
    }

    private static void printMenu() {
        System.out.println("1. 도서 추가");
        System.out.println("2. 전체 도서 목록");
        System.out.println("3. 도서 대출");
        System.out.println("4. 도서 반납");
        System.out.println("5. 도서 비교");
        System.out.println("6. 유형별 목록");
        System.out.println("99. 종료");
    }



    private static void addBook(Scanner sc) {
        if (count >= CAPACITY) {
            System.out.println("더 이상 등록할 수 없습니다(용량 초과).");
            return;
        }
        System.out.println("[도서 추가] 1.일반(종이책)  2.전자책  3.잡지");
        int type = readInt(sc, "선택 > ");

        System.out.print("제목: ");
        String title = sc.nextLine().trim();
        System.out.print("저자: ");
        String author = sc.nextLine().trim();
        int pages = readInt(sc, "페이지 수: ");

        Book b;
        switch (type) {
            case 1 -> {
                System.out.print("ISBN: ");
                String isbn = sc.nextLine().trim();
                b = new PaperBook(title, author, pages, isbn);
            }
            case 2 -> {
                double size = readDouble(sc, "파일 크기(MB): ");
                b = new EBook(title, author, pages, size);
            }
            case 3 -> {
                int issue = readInt(sc, "권(호)수: ");
                b = new Magazine(title, author, pages, issue);
            }
            default -> {
                System.out.println("유효하지 않은 종류입니다. 등록을 취소합니다.");
                return;
            }
        }

        library[count++] = b;
        System.out.printf("도서가 성공적으로 등록되었습니다. (ID: %d)%n", b.getIdNum());
    }

    private static void printAll() {
        System.out.println("[전체 도서 목록] (총 " + count + "권)");
        for (Book b : library) {
            if (b == null) break;
            System.out.println(b.getInfo());
        }
    }

    private static void borrowBook(Scanner sc) {
        int id = readInt(sc, "대출할 도서 ID: ");
        Book b = findById(id);
        if (b == null) {
            System.out.println("해당 ID의 도서를 찾을 수 없습니다.");
            return;
        }
        if (b.borrow()) System.out.println("대출 완료: " + b.getTitle());
        else System.out.println("이미 대출중인 도서입니다.");
    }

    private static void returnBook(Scanner sc) {
        int id = readInt(sc, "반납할 도서 ID: ");
        Book b = findById(id);
        if (b == null) {
            System.out.println("해당 ID의 도서를 찾을 수 없습니다.");
            return;
        }
        if (b.returnBook()) System.out.println("반납 완료: " + b.getTitle());
        else System.out.println("대출중이 아닌 도서입니다.");
    }

    private static void compareBooks(Scanner sc) {
        int id1 = readInt(sc, "첫 번째 도서 ID: ");
        int id2 = readInt(sc, "두 번째 도서 ID: ");
        Book b1 = findById(id1);
        Book b2 = findById(id2);
        if (b1 == null || b2 == null) {
            System.out.println("ID를 다시 확인하세요. (도서가 없습니다)");
            return;
        }
        System.out.println("- 1번: " + b1.getInfo());
        System.out.println("- 2번: " + b2.getInfo());
        System.out.println("=> 동일 책 여부: " + (b1.equals(b2) ? "동일" : "다름"));
    }

    private static void printByType(Scanner sc) {
        System.out.println("[유형별 목록] 1.종이책  2.전자책  3.잡지");
        int type = readInt(sc, "선택 > ");
        Class<?> clazz = switch (type) {
            case 1 -> PaperBook.class;
            case 2 -> EBook.class;
            case 3 -> Magazine.class;
            default -> null;
        };
        if (clazz == null) {
            System.out.println("유효하지 않은 선택입니다.");
            return;
        }
        for (Book b : library) {
            if (b == null) break;
            if (clazz.isInstance(b)) {
                System.out.println(b.getInfo());
            }
        }
    }



    private static Book findById(int id) {
        for (Book b : library) {
            if (b == null) break;
            if (b.getIdNum() == id) return b;
        }
        return null;
    }

    private static int readInt(Scanner sc, String prompt) {
        System.out.print(prompt);
        while (!sc.hasNextInt()) {
            sc.next();
            System.out.print("정수를 입력하세요 > ");
        }
        int val = sc.nextInt();
        sc.nextLine(); // 개행 제거
        return val;
    }

    private static double readDouble(Scanner sc, String prompt) {
        System.out.print(prompt);
        while (!sc.hasNextDouble()) {
            sc.next();
            System.out.print("숫자 형식을 입력하세요 > ");
        }
        double val = sc.nextDouble();
        sc.nextLine(); // 개행 제거
        return val;
    }
}

import java.util.Scanner;
import java.util.List;
import java.util.Map;

public class App {

    // 创建图书馆对象
    private static Library library = new Library();

    // 创建扫描器对象
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // 在这里可以进行测试
        while (true) {
            if (library.getCurrentUser() == null) {
                showLoginMenu();
            } else {
                showMainMenu();
            }
        }
    }

    // 登录菜单
    private static void showLoginMenu() {

        System.out.println("欢迎来到图书管理系统");
        System.out.println("1. 登录");
        System.out.println("2. 注册");
        System.out.println("3. 退出");
        System.out.print("请选择操作：");

        int choice = getIntInput();

        switch (choice) {
            case 1:
                login();
                break;
            case 2:
                register();
                break;
            case 3:
                System.out.println("感谢使用，再见！");
                logout();
                break;
            default:
                System.out.println("无效指令，请重新输入。");
        }
    }

    // 获取整数输入
    private static int getIntInput() {

        while (true) {
            // 获取用户输入
            String input = scanner.nextLine();
            try {
                // 将输入转换为整数
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.print("无效输入，请输入数字：");
            }

        }

    }

    // 登录
    private static void login() {
        System.out.print("请输入用户名：");
        String userName = scanner.nextLine();
        System.out.print("请输入密码：");
        String password = scanner.nextLine();

        library.login(userName, password);
    }

    // 注册
    private static void register() {
        System.out.print("请输入用户名：");
        String userName = scanner.nextLine();
        System.out.print("请输入密码：");
        String password = scanner.nextLine();

        library.register(userName, password);
    }

    // 注销
    private static void logout() {
        library.logout();
        // 清理资源，退出程序
        System.exit(0);
    }

    // 显示主菜单
    private static void showMainMenu() {

        // 根据用户权限显示不同菜单
        if (library.getCurrentUser().getRole().equals("admin")) {
            showAdminMenu();
        } else {
            showUserMenu();
        }

    }

    // 管理员菜单
    private static void showAdminMenu() {
        System.out.println("\n========== 管理员菜单 ==========");
        System.out.println("1. 添加图书（自动编号）");
        System.out.println("2. 删除图书");
        System.out.println("3. 查看所有图书");
        System.out.println("4. 按ID查询图书");
        System.out.println("5. 按书名搜索图书");
        System.out.println("6. 查看所有借阅记录");
        System.out.println("7. 注销");
        System.out.print("请选择操作：");

        int choice = getIntInput();

        switch (choice) {
            case 1:
                addBookAuto();
                break;
            case 2:
                deleteBook();
                break;
            case 3:
                viewBooks();
                break;
            case 4:
                searchBookById();
                break;
            case 5:
                searchBookByTitle();
                break;
            case 6:
                viewBorrowRecords();
                break;
            case 7:
                logout();
                break;
            default:
                System.out.println("无效指令，请重新输入。");
        }
    }

    // 用户菜单
    private static void showUserMenu() {
        System.out.println("\n========== 用户菜单 ==========");
        System.out.println("1. 查看所有图书");
        System.out.println("2. 按ID查询图书");
        System.out.println("3. 按书名搜索图书");
        System.out.println("4. 借书");
        System.out.println("5. 还书");
        System.out.println("6. 查看个人借阅记录");
        System.out.println("7. 注销");
        System.out.print("请选择操作：");

        int choice = getIntInput();

        switch (choice) {
            case 1:
                viewBooks();
                break;
            case 2:
                searchBookById();
                break;
            case 3:
                searchBookByTitle();
                break;
            case 4:
                borrowBook();
                break;
            case 5:
                returnBook();
                break;
            case 6:
                viewMyBorrowedBooks();
                break;
            case 7:
                logout();
                break;
            default:
                System.out.println("无效指令，请重新输入。");
        }
    }

    // 增加图书(自动编号)
    private static void addBookAuto() {
        System.out.print("请输入书名：");
        String title = scanner.nextLine();
        System.out.print("请输入作者：");
        String author = scanner.nextLine();

        library.addBook(title, author);
    }

    // 删除图书
    private static void deleteBook() {
        System.out.print("请输入要删除的图书ID：");
        int bookId = getIntInput();

        if (library.removeBook(bookId)) {
            System.out.println("图书删除成功！");
        } else {
            System.out.println("图书删除失败！");
        }
    }

    // 查看所有图书
    private static void viewBooks() {

        List<Book> books = library.getAllBooks();

        if (books.isEmpty()) {
            System.out.println("图书馆中暂无图书。");
        }

        System.out.println("\n========== 图书列表 ==========");
        System.out.printf("%-6s %-20s %-15s %s\n", "编号", "书名", "作者", "状态");
        System.out.println("---------------------------------");

        for (Book book : books) {
            System.out.println(book);
        }

    }

    // 按ID查询图书
    private static void searchBookById() {

        System.out.print("请输入图书ID：");

        int bookId = getIntInput();

        Book book = library.getBookById(bookId);

        if (book != null) {
            System.out.println("查询结果：");
            System.out.println("\n========== 图书列表 ==========");
            System.out.printf("%-6s \t%-20s \t%-15s \t%s\n", "编号", "书名", "作者", "状态");
            System.out.println("---------------------------------");
            System.out.println(book);
        } else {
            System.out.println("未找到该图书。");
        }
    }

    // 按书名搜索图书
    private static void searchBookByTitle() {

        System.out.print("请输入书名关键词：");
        String keyword = scanner.nextLine();

        List<Book> results = library.getBooksByTitle(keyword);

        if (results.isEmpty()) {
            System.out.println("未找到相关图书。");
        } else {

            System.out.println("查询结果：");
            System.out.println("\n========== 图书列表 ==========");
            System.out.printf("%-6s \t%-20s \t%-15s \t%s\n", "编号", "书名", "作者", "状态");
            System.out.println("---------------------------------");

            for (Book book : results) {
                System.out.println(book);
            }

        }
    }

    // 查询所有借书记录
    private static void viewBorrowRecords() {

        Map<String, List<Book>> borrowedBooks = library.getAllBorrowedBooks();

        if (borrowedBooks.isEmpty()) {
            System.out.println("当前没有借书记录。");
        } else {

            System.out.println("========== 借书记录 ==========");

            // 遍历所有借书记录
            // Map.Entry 接口用于遍历 Map 中的键值对，entrySet() 方法返回一个包含 Map 中所有键值对的 Set 集合
            for (Map.Entry<String, List<Book>> entry : borrowedBooks.entrySet()) {

                String userName = entry.getKey();
                List<Book> books = entry.getValue();

                System.out.printf("用户：%s\n", userName);
                System.out.printf("%-6s \t%-20s \t%-15s\n", "编号", "书名", "作者");
                System.out.println("---------------------------------");

                for (Book book : books) {
                    System.out.printf("%-6d \t%-20s \t%-15s\n", book.getId(), book.getTitle(), book.getAuthor());
                }
            }
        }

    }

    // 借书
    private static void borrowBook() {

        System.out.print("请输入要借阅的书籍编号:");

        int bookId = getIntInput();

        library.borrowBook(bookId, library.getCurrentUser().getUserName());

    }

    // 还书
    private static void returnBook() {

        System.out.print("请输入要归还的书籍编号:");

        int bookId = getIntInput();

        library.returnBook(bookId);

    }

    // 查看个人借阅记录
    private static void viewMyBorrowedBooks() {

        List<Book> borrowedBooks = library.getMyBorrowedBooks();

        if (borrowedBooks.isEmpty()) {
            System.out.println("您尚未借阅任何书籍。");
        } else {

            System.out.println("========== 借书记录 ==========");
            System.out.printf("%-6s \t%-20s \t%-15s\n", "编号", "书名", "作者");
            System.out.println("---------------------------------");

            for (Book book : borrowedBooks) {
                System.out.printf("%-6d \t%-20s \t%-15s\n", book.getId(), book.getTitle(), book.getAuthor());
            }

        }

    }

}

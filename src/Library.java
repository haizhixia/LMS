import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;

public class Library {

    /* 用于存储图书和用户的映射
        * 使用两个 Map 结构，分别用来存放图书数据（图书 ID → 图书对象）和用户数据（用户 userName → 用户对象），以便能够快速查找。
     * 为什么使用 Map 而不是 List？
        * 1. Map 可以通过键快速访问值，而 List 需要遍历整个列表来查找特定的元素。
        * 2. 查找效率：Map 的查找效率通常为 O(1)快速查找，而 List 的查找效率为 O(n)遍历查找。
        * 3. 适用场景：Map 更适合用于需要频繁查找、插入和删除操作的场景，而 List 更适合用于需要保持元素顺序的场景。
        * 意义：使用 Map 可以提高程序的性能和可维护性，减少不必要的遍历和查找操作。
     */
    private Map<Integer, Book> books;
    private Map<String, User> users;

    // 当前登录用户（admin / user）
    private User currentUser;

    private int nextBookId = 1;

    // 初始化图书和用户的映射
    public Library(){

        books = new HashMap<>();
        users = new HashMap<>();
        // 初始化默认数据
        initDefaultData();

    }

    // 初始化默认数据
    private void initDefaultData(){

        // 初始化用户数据
        users.put("admin", new User("admin", "123456", "admin"));
        users.put("user", new User("user", "123456", "user"));

        // 初始化图书数据
        books.put(1, new Book(1, "红楼梦", "曹雪芹"));
        books.put(2, new Book(2, "西游记", "吴承恩"));
        books.put(3, new Book(3, "三国演义", "罗贯中"));
        books.put(4, new Book(4, "水浒传", "施耐庵"));

        // 初始化下一个图书 ID
        nextBookId = 5;

    }

    // 增加图书（指定ID，用于图书数据初始化）
    /* 为什么这里是book，而不是bookId？
        * 1.因为我们需要传递整个图书对象，以便在方法内部进行更灵活的处理。
        * 2.通过传递整个对象，我们可以在方法内部访问和修改图书的各个属性，而不仅仅是图书 ID。
     */
    public boolean addBook(Book book){

        // 通过ID检查图书是否已存在
        if (books.containsKey(book.getId())) {
            return false;
        }

        // 将图书对象添加到 Map 中，键为图书 ID，值为图书对象
        books.put(book.getId(), book);

        // 更新下一个图书 ID
        if (book.getId() >= nextBookId) {
            nextBookId = book.getId() + 1;
        }
        return true;

    }

    // 增加图书（自动生成ID）
    public Book addBook(String title, String author){

        // 创建图书对象
        Book book = new Book(nextBookId++, title, author);
        books.put(book.getId(), book);
        return book;

    }

    // 删除图书
    public boolean removeBook(int bookId){

        /* 1. 通过 bookId 获取图书 ID，并使用 books.containsKey(bookId) 检查该 ID 是否已经存在于 books Map 中。
         * bookId 的读取不是显式的变量引用，而是通过 Map 的键值查找机制
         */
        Book book = books.get(bookId);

        // 2. 通过 bookId 获取图书对象，并检查该对象是否存在
        if (book == null) {
            return false;
        }

        // 3. 检查图书是否已借出
        if (book.isBorrowed()){
            System.out.println("图书已借出，无法删除！");
            return false;
        }

        // 4. 从 Map 中删除图书
        books.remove(bookId);
        return true;

    }

    // 查询所有图书
    public List<Book> getAllBooks(){

        // 返回图书的集合
        return new ArrayList<>(books.values());

    }

    // 根据ID获取图书
    public Book getBookById(int BookId) {
        return books.get(BookId);
    }

    // 根据书名获取图书
    public List<Book> getBooksByTitle(String title) {

        // 创建一个用于存放查询结果的列表
        List<Book> result = new ArrayList<>();

        // 遍历所有图书，查找匹配的书名
        for (Book book : books.values()) {

            // 如果书名匹配，则将其添加到结果列表中
            /* 
             * 这里有两种查找方式
                * 1. 直接使用 equals 方法进行精确查找：book.getTitle().equals(title)
                * 2. 使用 contains 方法进行模糊查找：book.getTitle().contains(title)
             * 选择哪种方式取决于具体需求：
                * - 如果需要精确匹配，则使用 equals 方法。
                * - 如果需要模糊匹配，则使用 contains 方法。
             * 
             * 非常经典且实用的字符串模糊匹配写法:book.getTitle().toLowerCase().contains(keyword.toLowerCase())
             * 拆分后代码如下：
                * 1. 获取书名：book.getTitle()
                * 2. 将书名转换为小写：book.getTitle().toLowerCase()
                * 3. 将关键字转换为小写：keyword.toLowerCase()
                * 4. 使用 contains 方法进行模糊查找：book.getTitle().toLowerCase().contains(keyword.toLowerCase())
             * 
             */
            if (book.getTitle().toLowerCase().contains(title.toLowerCase())) {
                result.add(book);
            }

        }
        return result;

    }

    // 借书
    public boolean borrowBook(int bookId, String userName) {

        // 1. 根据 bookId 获取图书对象
        Book book = books.get(bookId);

        // 2. 检查图书是否存在
        if (book == null) {
            System.out.println("图书不存在！");
            return false;
        }

        // 3. 检查图书是否已借出
        if (book.isBorrowed()) {
            System.out.println("图书已借出！");
            return false;
        }

        // 4. 借出图书：标记图书为已借出，并记录借阅者信息
        book.setBorrowed(true);
        book.setBorrower(userName);
        System.out.println("借书成功！");
        return true;

    }

    // 还书
    public boolean returnBook(int bookId) {

        // 1. 根据 bookId 获取图书对象
        Book book = books.get(bookId);

        // 2. 检查图书是否存在
        if (book == null) {
            System.out.println("图书不存在！");
            return false;
        }

        // 3. 检查图书是否已借出
        if (!book.isBorrowed()) {
            System.out.println("图书未借出！");
            return false;
        }

        // 4. 还书：归还图书，标记图书为未借出，并清空借阅者信息
        book.setBorrowed(false);
        book.setBorrower(null);
        System.out.println("还书成功！");
        return true;

    }

    // 获取下一个图书 ID
    public int getNextBookId() {
        return nextBookId;
    }

    // 获取当前登录用户
    public User getCurrentUser() {
        return currentUser;
    }

    // 用户登录
    public boolean login(String userName, String password) {

        // 1. 检查用户是否存在
        User user = users.get(userName);
        if (user == null) {
            System.out.println("用户不存在！");
            return false;
        }

        // 2. 检查密码是否正确
        if (!user.getPassword().equals(password)) {
            System.out.println("密码错误！");
            return false;
        }

        // 3. 登录成功，设置当前用户
        currentUser = user;
        System.out.println("登录成功！欢迎 " + userName);
        return true;

    }

    // 新用户注册
    public boolean register(String userName, String password) {

        // 1.检查用户是否已存在
        if (users.containsKey(userName)) {
            System.out.println("用户已存在！");
            return false;
        }

        // 2. 创建新用户并添加到用户列表
        User newUser = new User(userName, password, "user");
        users.put(userName, newUser);
        System.out.println("注册成功！欢迎 " + userName);
        return true;

    }

    // 用户注销
    public void logout() {
        currentUser = null;
        System.out.println("注销成功！");
    }

    // 用户查看自己的借阅记录
    public List<Book> getMyBorrowedBooks() {

        // 创建一个用于存放借阅记录的列表
        List<Book> borrowedBooks = new ArrayList<>();

        // 遍历所有图书，找出当前用户借阅的图书
        for (Book book : books.values()) {

            // 作用：判断图书是否被借出，并且借阅者是否为当前用户
            if (book.isBorrowed() && currentUser != null && book.getBorrower().equals(currentUser.getUserName())) {
                borrowedBooks.add(book);
            }

        }
        return borrowedBooks;

    }

    // 管理员查看所有借阅记录
    public Map<String, List<Book>> getAllBorrowedBooks() {

        // 创建一个用于存放所有借阅记录的映射
        Map<String, List<Book>> allBorrowedBooks = new HashMap<>();

        // 遍历所有图书，找出所有被借出的图书
        for (Book book : books.values()) {

            if (book.isBorrowed()) {

                // 注：可以使用Java 8的lambda表达式简化代码：allBorrowedBooks.computeIfAbsent(book.getBorrower(), k -> new ArrayList<>()).add(book);

                // 获取借阅者信息
                String borrower = book.getBorrower();

                // 获取借阅记录
                List<Book> borrowedBooks = allBorrowedBooks.get(borrower);
                if (borrowedBooks == null) {

                    // 如果借阅者没有借阅记录，则创建一个新的列表
                    borrowedBooks = new ArrayList<>();

                    // 将新创建的列表放入映射中
                    allBorrowedBooks.put(borrower, borrowedBooks);

                }
                borrowedBooks.add(book);
            }

        }
        return allBorrowedBooks;

    }

}

import java.util.Scanner;

class Student {
    private String id;
    private String name;
    private double score;

    public Student() {
    }

    public Student(String id, String name, double score) {
        this.id = id;
        this.name = name;
        this.score = score;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public String getRank() {
        if (score >= 8.0) {
            return "Gioi";
        } else if (score >= 6.5) {
            return "Kha";
        } else {
            return "Trung Binh";
        }
    }

    @Override
    public String toString() {
        return "Ma: " + id + ", Ten: " + name + ", Diem: " + score + ", Hoc luc: " + getRank();
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student[] students = new Student[100];
        int count = 0;
        int choice;

        do {
            System.out.println("1. Nhap danh sach sinh vien");
            System.out.println("2. Hien thi danh sach sinh vien");
            System.out.println("3. Sap xep theo hoc luc giam dan");
            System.out.println("4. Thoat");
            System.out.print("Chon chuc nang: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Nhap so luong sinh vien: ");
                    int n = sc.nextInt();
                    sc.nextLine();

                    for (int i = 0; i < n; i++) {
                        String id;
                        while (true) {
                            System.out.print("Nhap ma SV: ");
                            id = sc.nextLine();
                            if (id.startsWith("SV") && id.length() == 5) {
                                break;
                            }
                        }

                        System.out.print("Nhap ho ten: ");
                        String name = sc.nextLine();
                        System.out.print("Nhap diem TB: ");
                        double score = sc.nextDouble();
                        sc.nextLine();
                        students[count++] = new Student(id, name, score);
                    }
                    break;
                case 2:
                    for (int i = 0; i < count; i++) {
                        System.out.println(students[i]);
                    }
                    break;
                case 3:
                    for (int i = 0; i < count - 1; i++) {
                        for (int j = i + 1; j < count; j++) {
                            if (students[i].getScore() < students[j].getScore()) {
                                Student temp = students[i];
                                students[i] = students[j];
                                students[j] = temp;
                            }
                        }
                    }
                    System.out.println("Da sap xep xong");
                    break;
                case 4:
                    break;
            }
        } while (choice != 4);
    }
}

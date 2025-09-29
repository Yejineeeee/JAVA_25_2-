package prac_4;

import java.util.Scanner;

public class exam_4 {

    static final int MAX = 10;
    static String[] nameList = new String[MAX];
    static int[] valueList = new int[MAX];
    static int size = 0;        
    static int balance = 0;    

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean run = true;

        while (run) {
            System.out.println("가계부 1=수입 2=지출 3=삭제 4=출력 5=종료>>");
            System.out.print("선택> ");
            int num = Integer.parseInt(scanner.nextLine().trim());

            if (num == 1) { // 수입
                if (size >= MAX) { System.out.println("목록이 가득 찼습니다."); continue; }
                System.out.print("내역>> ");
                String item = scanner.nextLine();
                System.out.print("금액>> ");
                int amount = Integer.parseInt(scanner.nextLine().trim());
                addBook(nameList, valueList, item, amount);        // ← 4개 인자
            } else if (num == 2) { // 지출
                if (size >= MAX) { System.out.println("목록이 가득 찼습니다."); continue; }
                System.out.print("내역>> ");
                String item = scanner.nextLine();
                System.out.print("금액>> ");
                int amount = Integer.parseInt(scanner.nextLine().trim());
                addBook(nameList, valueList, item, -amount);       // ← 지출은 음수로
            } else if (num == 3) { // 삭제
                System.out.print("삭제할 내역>> ");
                String item = scanner.nextLine();
                if (removeBook(nameList, valueList, item)) {
                    System.out.println("삭제되었습니다.");
                } else {
                    System.out.println("해당 내역을 찾지 못했습니다.");
                }
            } else if (num == 4) { // 출력
                showBook(nameList, valueList, item, balance);
            } else if (num == 5) {
                run = false;
            } else {
                System.out.println("1~5 중에 골라주세요.");
            }
        }

        System.out.println("프로그램을 종료합니다.");
        scanner.close();
    }

  
    static void addBook(String[] nameList, int[] valueList, String item, int amount) {
        nameList[size]  = item;
        valueList[size] = amount;  // 수입=양수, 지출=음수
        balance += amount;         // 잔액 반영
        size++;
    }

   
    static boolean removeBook(String[] nameList, int[] valueList, String item) {
        int idx = -1;
        for (int i = 0; i < size; i++) {
            if (nameList[i].equals(item)) { idx = i; break; }
        }
        if (idx == -1) return false;

        balance -= valueList[idx];                 // 잔액 되돌리기

        // 앞으로 당겨 채우기
        for (int i = idx; i < size - 1; i++) {
            nameList[i]  = nameList[i + 1];
            valueList[i] = valueList[i + 1];
        }
        nameList[size - 1]  = null;
        valueList[size - 1] = 0;
        size--;
        return true;
    }

  
    static void showBook(String[] nameList, int[] valueList, String item, int balance) {
        if (size == 0) {
            System.out.printf("등록된 내역이 없습니다.", balance);
            return;
        }
        for (int i = 0; i < size; i++) {
            System.out.printf("%s: %d원%n", nameList[i], valueList[i]);
        }
        System.out.printf("잔액: %d원%n", balance);
    }
}

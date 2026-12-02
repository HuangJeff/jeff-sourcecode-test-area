package my.example;

import java.util.Scanner;

/**
 * java.util.Scanner類別：用來解析來自鍵盤(標準輸入 System.in)、檔案或字串的基本資料型別與字串。
 * 繪製一個用 \* 畫成三角型圖型(若輸入偶數，將自動少一行)
 * 若輸入偶數，將自動少一行，是因為星號數是1,3,5,7.......5,3,1的規律,
 * 是以奇數行為成長，所以輸入8的話，輸出會和7一樣(沒有8行的菱形)。
 */
public class Stars01 {
    /**
     * 建構式：用這裡當起點
     * @param stars：三角星星的行數
    */
    public Stars01(int stars) {
        int nums = stars;
        System.out.println("This is Stars Math..." + stars);
        //若輸入偶數,將自動少ㄧ行
        /*if (stars % 2 == 0) {
            nums = stars - 1;
        }*/
        this.printStars(nums);
    }

    /**
     * 列印 星星 的Method
     * @param starNums : 行數
     */
    public void printStars(int starNums) {
        for(int i = 1;i <= starNums; i++) {
            if(i % 2 == 0)  continue;
            // print 空格
            int n = ((starNums - i) / 2);
            while (n > 0) {
                System.out.print(" ");
                n--;
            }
            // print * 符號
            for(int j = i;j > 0;j--) {
                System.out.print("*");
            }
            //換下一行
            System.out.println();
        }
    }


    public static void main(String[] args) {
        //new Stars01();
        try {
            System.out.print("請輸入你要的星星行數::");
            Scanner scanner = new Scanner(System.in);
            int starLines = scanner.nextInt();
            System.out.println("您輸入的星星行數是 :: " + starLines);

            scanner.close();
            //把參數傳入
            new Stars01(starLines);
        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}
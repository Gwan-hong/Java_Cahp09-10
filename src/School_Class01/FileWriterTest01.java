package School_Class01;

import java.io.FileWriter;
import java.util.Scanner;

public class FileWriterTest01 {
        public static void main(String args[]) throws Exception {
            Scanner stdin = new Scanner(System.in);
            String source = "비어 있어야 비로소 가득해지는 사랑\n" + "영원히 사랑한다는 것은\n" + "평온한 마음으로 아침을 맞는다는 것입니다.\n";
            System.out.print("파일명을 입력하세요 : ");
            String s = stdin.next();
            FileWriter fw = new FileWriter(s);
            fw.write(source);
            fw.close();
            System.out.print(s + "파일이 생성되었습니다\n");
        }
    }


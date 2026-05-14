import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.regex.Pattern;
import java.util.regex.Matcher;
import java.util.Scanner;

void main() {
    String cd;
    try {
        File f2 = new File("code2.txt");
        if (f2.createNewFile()) {
            System.out.println("File created");
        } else {
            System.out.println("File already exists");
        }
        String c = Files.readString(Path.of("code.txt"));
        System.out.println(c);
    } catch (Exception ex) {
        System.out.println(ex);
    }

    try (BufferedReader r = new BufferedReader(new FileReader("code.txt"));
         BufferedWriter w = new BufferedWriter(new FileWriter("code2.txt"))) {
        
        StringBuilder b = new StringBuilder();
        String l;
        while ((l = r.readLine()) != null) {
            b.append(l).append(System.lineSeparator());
        }
        cd = b.toString();

        String p1 = "\\/\\/.*";
        String p2 = "\\/\\*[\\s\\S]*?\\*\\/";
        Pattern pt1 = Pattern.compile(p1);
        Pattern pt2 = Pattern.compile(p2);
        Matcher m1 = pt1.matcher(cd);
        Matcher m2 = pt2.matcher(cd);

        while (m1.find()) {
            cd = cd.replace(m1.group(), "");
        }
        while (m2.find()) {
            cd = cd.replace(m2.group(), "");
        }

        w.write(cd);
    } catch (IOException ex) {
        System.out.println(ex);
    }
}

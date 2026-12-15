/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.filemanipulation1;

/**
 *
 * @author Angel
 */
import java.io.*;
public class FileManipulation1 {

    public static void main(String[] args)throws IOException {
        FileOutputStream fout = new FileOutputStream("student.txt");
        
        String text= " Welcome to java file manipulation1 ";
        fout.write(text.getBytes());
        fout.close();
        System.out.println("data written successfully");
        FileInputStream fin = new FileInputStream("student.txt");
        
        int c;
        System.out.println("Reading file");
        while((c = fin.read())!= -1){
            System.out.print((char)c);
        }
        fin.close();
    }
}
/*
Students:
Yoseph Daniel
Yoseph Zewdu
Nejat Nuru
Biruk Shiferaw
Edlawit Wendimagegne
Eden Hussen

*/
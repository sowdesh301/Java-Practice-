package com.java;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;
class file
{ 
public static void main(String [] args)throws IOException
{
File file = new File("data.txt");
FileWriter fw = new FileWriter(file);
fw.write("java");
fw.flush();

}
}
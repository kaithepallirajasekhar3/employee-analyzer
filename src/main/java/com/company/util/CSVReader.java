package com.company.util;
import com.company.model.Employee;
import java.io.*;import java.util.*;
public class CSVReader {
    public static Map<Integer,Employee> read(String path)throws IOException{
        Map<Integer,Employee> map=new HashMap<>();
        try(BufferedReader br=new BufferedReader(new FileReader(path))){
            br.readLine();String line;
            while((line=br.readLine())!=null){
                String[] p=line.split(",");
                int id=Integer.parseInt(p[0].trim());
                String f=p[1],l=p[2];
                double s=Double.parseDouble(p[3]);
                Integer m=(p.length>4&&!p[4].isEmpty())?Integer.parseInt(p[4]):null;
                map.put(id,new Employee(id,f,l,s,m));
            }
        }
        return map;
    }
}

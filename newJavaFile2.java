/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */

/**
 *
 * @author hima
 */
public class newJavaFile2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        // TODO code application log
    for (int i=2; i<=20; i++){
      if(i>=7&& i<=11 ){
          continue;
      }
      int count=0;
    for(int j=1; j<=i;j++ ){
        if(i%j==0){
            count++;
        }
      }
    if(count==2){
        System.out.println(i);
    }
    
    }    
    }
}
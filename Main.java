import java.util.ArrayList;
import java.util.Scanner;

import models.*;

public class Main {
    static void register() {
    // code to be executed
  }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int cantidadCursos = 0, contador = 0;
        String contenedor = "";
        String scanTitle, scanProfessor, scanPlataform = "";
        int scanDuration, scanRoom, scanMaxQuota = 0;

        ArrayList<OnlineCourse> arrayOnlineCourse = new ArrayList<>();
        ArrayList<OnSiteCourse> arrayOnSiteCourse = new ArrayList<>();
        //Pregunte cuántos cursos desea registrar el usuario
        System.err.println("Ingrese la cantidad de cursos a registrar: ");
        cantidadCursos = scan.nextInt();
        if(cantidadCursos < 1){
            System.err.println("Elija un valor positivo");
        }
        while (contador<cantidadCursos) {
            System.err.println("Curso #"+ (contador+1));
            System.err.print("Type: ");
            scan.nextLine();
            contenedor = scan.next();
            if (contenedor.equals("Online")) {
                System.err.print("Title: ");
                scan.nextLine();
                scanTitle = scan.nextLine();
                
                System.err.print("Duration(hs): ");
                scanDuration = scan.nextInt();
                if (scanDuration < 1) {
                    System.err.println("Duration no valido");
                    break;
                }
                System.err.print("Professor: ");
                scan.nextLine();
                scanProfessor = scan.nextLine();
                
                System.err.print("Plataform: ");
                scanPlataform = scan.next();

                if (scanProfessor.equals("")) {
                    arrayOnlineCourse.add(new OnlineCourse(scanTitle,scanDuration , scanPlataform ));
                }else{
                    arrayOnlineCourse.add(new OnlineCourse(scanTitle,scanDuration ,scanProfessor , scanPlataform ));
                }
                
            }if (contenedor.equals("OnSite")) {
                System.err.print("Title: ");
                scan.nextLine();
                scanTitle = scan.nextLine();
                
                System.err.print("Duration(hs): ");
                scanDuration = scan.nextInt();
                if (scanDuration < 1) {
                    System.err.println("Duration no valido");
                    break;
                }
                System.err.print("Professor: ");
                scan.nextLine();
                scanProfessor = scan.nextLine();
                
                System.err.print("Room: ");
                scanRoom = scan.nextInt();

                System.err.print("Quota: ");
                scanMaxQuota = scan.nextInt();
                if(scanMaxQuota < 1){
                    System.err.println("Quota no valido");
                    break;
                }

                if (scanProfessor.equals("")) {
                    arrayOnSiteCourse.add(new OnSiteCourse(scanTitle,scanDuration, scanRoom, scanMaxQuota));
                }else{
                    arrayOnSiteCourse.add(new OnSiteCourse(scanTitle,scanDuration ,scanProfessor , scanRoom, scanMaxQuota ));
                }
                
            }
            contador++;
        }
        //print los cursos
        System.err.println("--- Información de cursos registrados ---");
        for (OnlineCourse onlineCourse : arrayOnlineCourse) {
            System.err.println(onlineCourse.showInformation());
        }
        for (OnSiteCourse onSiteCourse : arrayOnSiteCourse) {
            System.err.println(onSiteCourse.showInformation());
        }
        
        scan.close();
    }
}
import jdk.jshell.execution.Util;

import java.time.LocalDate;


    static void main(String[] args) {
User u = new User("jAn", "noVÁK", LocalDate.of(2005, 3, 12), Utils.generateEmail("jan", "novak"), Utils.generatePassword(10));
System.out.println(u);




    }

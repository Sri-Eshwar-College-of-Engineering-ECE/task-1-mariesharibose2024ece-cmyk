import java.util.Scanner;

class DoctorModule {
       void showDoctor() {
              Scanner s = new Scanner(System.in);
             System.out.print("Enter doctor name: ");
      String name = s.next();

        System.out.println("Doctor " + name + " details are displayed");
}}

    class PrescriptionModule {
            void viewPrescription() {
           Scanner s = new Scanner(System.in);

                     System.out.print("Enter patient name: ");
        String name = s.next();
                 System.out.println("Prescription for " + name + " is displayed");
    }}

      class LabTestModule {
    void bookTest() {
               Scanner s = new Scanner(System.in);
             System.out.print("Enter test name: ");

                  String test = s.next();
        System.out.println(test + " lab test is booked");  }
       }

class PharmacyModule {
        void orderMedicine() {
                 Scanner s = new Scanner(System.in);

               System.out.print("Enter medicine name: ");

        String med = s.next();
           System.out.println("Medicine " + med + " is ordered");
    }   }

     class FeedbackModule {
        
     void giveFeedback() {
             Scanner s = new Scanner(System.in);
         System.out.print("Enter feedback: ");

                   String fb = s.next();
                   
              System.out.println("Feedback received: " + fb);
    }  }

public class ModularHealthcarePortal {
    public static void main(String[] args) {
          DoctorModule doctor = new DoctorModule();
         
           PrescriptionModule prescription = new PrescriptionModule();
    LabTestModule lab = new LabTestModule();

         PharmacyModule pharmacy = new PharmacyModule();

     FeedbackModule feedback = new FeedbackModule();

     doctor.showDoctor();
        prescription.viewPrescription();
           lab.bookTest();

  pharmacy.orderMedicine();
        feedback.giveFeedback();
       }
           }
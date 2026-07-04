package com.bankLoan_ManagementSystem;

public class PersonalLoan extends Loan {

    void getPersonalLoanDocmentInfo() {
        System.out.println("All Personal Loan documents have been Verified");
    }

    @Override
    String hello() {
        return "Hello Java Srikanth";
    }

    public static void main(String[] args) {

        // Upcasting
        Loan l = new PersonalLoan();

        System.out.println(l.hello());

        // Downcasting (Valid)
        PersonalLoan pl2 = (PersonalLoan) l;
        pl2.getPersonalLoanDocmentInfo();

        // Child Object & Child Reference
        PersonalLoan pl = new PersonalLoan();

        double salary = pl.getCustomerSalary();
        int cibil = pl.getCibilScore();
        int age = pl.getCustomerAge();

        System.out.println("Enter Aadhaar Details:");
        String aadhar = sc.next();

        System.out.println("Enter PAN Number:");
        String pan = sc.next();

        System.out.println("Enter Phone Number:");
        String phone = sc.next();

        if (salary >= 1000000.00 &&
            cibil >= 300 && cibil <= 900 &&
            age >= 25 &&
            pl.validateAadhaar(aadhar) &&
            pl.validatePAN(pan) &&
            pl.validatePhone(phone)) {

            System.out.println("Congratulations!");
            System.out.println("You are Eligible for Personal Loan!");
            System.out.println("Your Loan ROI is: " + pl.roiInfo());

            String address = pl.getAddressInfo();
            System.out.println("Customer Address is: " + address);

            pl.getPersonalLoanDocmentInfo();

        } else {
            System.out.println("You are not Eligible for Personal Loan. Try after sometime!");
        }
    }
}

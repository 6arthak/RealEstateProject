public class House {
    private String address;
    private double price;
    private double downPayment;
    private double mortgageRate;

    // constructor for basic listing
    public House(String address, double price) {
        this.address = address;
        this.price = price;
        this.downPayment = -1;
        this.mortgageRate = -1;
    }

    // constructor for full listing
    public House(String address, double price, double downPayment, double mortgageRate) {
        this.address = address;
        this.price = price;
        this.downPayment = downPayment;
        this.mortgageRate = mortgageRate;
    }

    public double calculateMortgagePayment() {
        if (downPayment < 0 || mortgageRate < 0) {
            return -1;
        }

        double principal = price - downPayment;
        double monthlyRate = mortgageRate / 100 / 12;
        int totalPayments = 360;

        if (monthlyRate == 0) {
            return principal / totalPayments;
        }

        double monthlyPayment = (principal * monthlyRate) /
                (1 - Math.pow(1 + monthlyRate, -totalPayments));

        return monthlyPayment;
    }

    public double calculateTotalCost() {
        if (downPayment < 0 || mortgageRate < 0) {
            return -1;
        }

        double monthlyPayment = calculateMortgagePayment();
        double totalCost = (monthlyPayment * 360) + downPayment;
        return totalCost;
    }

    public void printHouseDetails() {
        System.out.println("Address: " + address);
        System.out.println("Price: $" + price);

        if (downPayment < 0) {
            System.out.println("Down Payment: N/A");
        } else {
            System.out.println("Down Payment: $" + downPayment);
        }

        if (mortgageRate < 0) {
            System.out.println("Mortgage Rate: N/A");
        } else {
            System.out.println("Mortgage Rate: " + mortgageRate + "%");
        }

        if (calculateMortgagePayment() < 0) {
            System.out.println("Monthly Mortgage Payment: N/A");
        } else {
            System.out.printf("Monthly Mortgage Payment: $%.2f%n", calculateMortgagePayment());
        }

        if (calculateTotalCost() < 0) {
            System.out.println("Total Cost: N/A");
        } else {
            System.out.printf("Total Cost: $%.2f%n", calculateTotalCost());
        }

        System.out.println();
    }

    // getters
    public String getAddress() {
        return address;
    }

    public double getPrice() {
        return price;
    }

    public double getDownPayment() {
        return downPayment;
    }

    public double getMortgageRate() {
        return mortgageRate;
    }

    // setters
    public void setAddress(String address) {
        this.address = address;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setDownPayment(double downPayment) {
        this.downPayment = downPayment;
    }

    public void setMortgageRate(double mortgageRate) {
        this.mortgageRate = mortgageRate;
    }
}
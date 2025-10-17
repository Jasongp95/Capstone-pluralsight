public class Transaction {
    public static void main(String[] args) {

        class Transaction {
            private String date;
            private String time;
            private String description;
            private String vendor;
            private double amount;

            public Transaction(String date, String time, String description, String vendor, double amount) {
                this.date = date;
                this.time = time;
                this.description = description;
                this.vendor = vendor;
                this.amount = amount;
            }

            @Override
            public String toString() {
                return date + "|" + time + "|" + description + "|" + vendor + "|" + amount;
            }

            public static Transaction fromCSV(String csvLine) {
                String[] parts = csvLine.split("\\|");
                return new Transaction(String csvLine {
                };
            }

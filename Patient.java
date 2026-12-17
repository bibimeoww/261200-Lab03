// 650610875 Papitchaya Homjan
public class Patient {
    private int id;        // patient's ID
    private String name;   // patient's full name
    private int birthYear; // patient's year of birth (CE)
    private double height; // patient's height in centimeters
    private double weight; // patient's weight in kilograms
    private String bloodGroup; // patient's bloodGroup
    private String phoneNumber; // patient's phoneNumber

    public Patient(int id, String name, int birthYear, double height, double weight) {
        this.id = id;
        this.name = "Unknown";
        if (birthYear <= 2026)                  //this year is 2026, no future child
            this.birthYear = birthYear;
        else
            this.birthYear = 2000;              // assume that default birthyear is 2000
        if (30 <= height && height <= 300)      // Thai height range 30-300 cm
            this.height = height;
        else
            this.height = 160;                  // average Thai height base on Wikipedia
        if (0.5 <= weight && weight <= 500)     // Thai weight range 0.5-500 kg
            this.weight = weight;
        else
            this.weight = 60;                   // average Thai weight

    }


    public Patient(int id, String name, int birthYear, double height, double weight, String bloodGroup, String phoneNumber){
        if (id > 0){                                            // validate patient ID
            this.id = id;
        }else {
            this.id = 999;
        }

        if ( name != null && !name.trim().isEmpty()){
            this.name = name.trim();                            // validate patient name (จะต้องไม่ว่าง)
        }else {
            this.name = "Unknown";
        }

        if (birthYear >= 1900 && birthYear <= 2026){            //  validate birthYear within reasonable range 1900-2026
            this.birthYear = birthYear;
        }else {
            this.birthYear = 2000;
        }

        if (height >= 30.0 && height <= 300.0){                 // Validate height in 30.0-300.0 cm.
            this.height = height;
        }else {
            this.height = 160.0;
        }

        if (weight >= 0.5 && weight <= 500.0){                  // Validate weight in 0.5-500.0 kg.
            this.weight = weight;
        }else {
            this.weight = 60.0;
        }

        if (isValidBloodGroup(bloodGroup)){                     // ตรวจสอบกรุ๊ปเลือด
            this.bloodGroup = bloodGroup.trim().toUpperCase();
        }else {
            this.bloodGroup = "Unknown";
        }

        if(isValidPhoneNumber(phoneNumber)){                    // ตรวจสอบเบอร์โทรศัพท์
            this.phoneNumber = phoneNumber.trim();
        }else {
            this.phoneNumber = "Unknown";
        }
    }


    //constructor ที่ไม่รับพารามิเตอร์ใด ๆ
    public Patient(){
        // if nothing is provided id = 999, name = Unknown birthYear = 2026 use default height and weight
        this(999, "Unknown", 2026, 160, 60);
    }

    // Checks whether the given blood group is a valid ABO or ABO+Rh type
    private boolean isValidBloodGroup(String bloodGroup){
        if (bloodGroup == null){
            return false;
        }
        // ตัดช่องว่างหัวท้ายแล้วแปลงเป็นตัวพิมพ์ใหญ่ไม่ให้ติดเรื่องตัวพิมพ์ใหญ่พิมพ์เล็ก
        String normalized = bloodGroup.trim().toUpperCase();
        return normalized.equals("A") || normalized.equals("B")
                ||normalized.equals("AB") || normalized.equals("O")
                ||normalized.equals("A+") || normalized.equals("A-")
                ||normalized.equals("B+") || normalized.equals("B-")
                ||normalized.equals("AB+") || normalized.equals("AB-")
                ||normalized.equals("O+") || normalized.equals("O-");
    }

    // Checks whether the given phone number contains only allowed characters (digits, '+', '(', ')', '-') and has at least 7 digits
    private boolean isValidPhoneNumber(String phoneNumber){
        if (phoneNumber == null || phoneNumber.trim().isEmpty()){
            return false;
        }
        String trimmed = phoneNumber.trim();
        // ลบอักขระที่ไม่ใช่ตัวเลขออกเพื่อนับจำนวนตัวหลักของตัวเลขทั้งหมด
        String digitsOnly = trimmed.replaceAll("[^0-9]", "");
        return trimmed.matches("[0-9+()\\-]+") && digitsOnly.length() >= 7;
    }

    public int getId() {
        return this.id;                             // return ID
    }
    public String getName() {
        return this.name;                           // return Name
    }
    public int getBirthYear() {
        return this.birthYear;                      // return birthYear
    }
    public double getHeight() {
        return this.height;                         // return height
    }
    public double getWeight() {
        return this.weight;                         // return weight
    }
    public String getBloodGroup() {
        return this.bloodGroup;                     // return bloodGroup
    }
    public String getPhoneNumber() {
        return this.phoneNumber;                    // return phoneNumber
    }

    // คำนวณค่าดัชนีม่วลกาย  return BMI ที่ได้
    public double getBMI() {
        double heightInMeters = this.height / 100.0;
        return this.weight / (heightInMeters * heightInMeters);
    }

    public int getAge(int currentYear){
        // verify currentYear
        if (currentYear > 2000)                 // assumption is that the system is used after 2000
            return currentYear - birthYear;
        return -1;                              // id below -1 will be marked "high attention"
    }
    public String getDetails(int currentYear) {
        return "Patient Name: " + name + "\n" +
                "Patient Age: " + getAge(currentYear) + "\n" +
                "Patient Height (cm): " + height + "\n" +
                "Patient Weight (kg): " + weight + "\n" +
                "Patient Blood Group: " + bloodGroup + "\n" +
                "Patient Phone Number: " + phoneNumber + "\n" +
                String.format("Patient BMI: %.2f", getBMI());
    }


}





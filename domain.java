public class DomainName {
    // Private attribute to store the domain name
    private String domainName;

    // No-argument constructor
    public DomainName() {
        this.domainName = "";
    }

    // Constructor with parameter
    public DomainName(String name) {
        this.domainName = name;
    }

    // Setter method with validation
    public void setDomainName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.domainName = name.trim();
        } else {
            System.out.println("Invalid domain name");
        }
    }

    // Getter method
    public String getDomainName() {
        return domainName;
    }

    // toString() method
    @Override
    public String toString() {
        return domainName;
    }

    // equals() method
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        DomainName other = (DomainName) obj;
        return domainName.equals(other.domainName);
    }

    // Method to check if domain starts with "www"
    public boolean startsWithWww() {
        return domainName.startsWith("www.");
    }

    // Method to get the extension (after the last dot)
    public String getExtension() {
        int lastDot = domainName.lastIndexOf(".");
        if (lastDot == -1) return "unknown";
        return domainName.substring(lastDot + 1);
    }

    // Method to get the name between "www" and extension
    public String getDomainPart() {
        int firstDot = domainName.indexOf(".");
        int lastDot = domainName.lastIndexOf(".");
        if (firstDot == -1 || lastDot == -1 || firstDot == lastDot) {
            return "unknown";
        }
        return domainName.substring(4, firstDot); // skip "www"
    }
}

public class FullName {
    private String lastName;
    private String firstName;
    private String middleName;

    public FullName() {
        this(null, null, null);
    }

    public FullName(String firstName) {
        this(null, firstName, null);
    }

    public FullName(String lastName, String firstName, String middleName) {
        this.lastName = normalize(lastName);
        this.firstName = normalize(firstName);
        this.middleName = normalize(middleName);
    }

    private String normalize(String value) {
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = normalize(lastName);
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = normalize(firstName);
    }

    public String getMiddleName() {
        return middleName;
    }

    public void setMiddleName(String middleName) {
        this.middleName = normalize(middleName);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (lastName != null) {
            sb.append(lastName);
        }
        if (firstName != null) {
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(firstName);
        }
        if (middleName != null) {
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(middleName);
        }
        return sb.toString();
    }
}
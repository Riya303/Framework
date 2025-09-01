package pojoclasses;

import com.fasterxml.jackson.annotation.JsonProperty;

public class GetUsers {
    private int id;
    private String email;
    @JsonProperty("first_name")
    private String first_name;
    
    @JsonProperty("last_name")
     private String last_name;

      private String avatar;

      GetUsers() {
        // Default constructor is required for Jackson
      }

      GetUsers(int id, String email, String first_name, String last_name, String avatar) {
        this.id = id;
        this.email = email;
        this.first_name = first_name;
        this.last_name = last_name;
        this.avatar = avatar;
      }

        public int getId() {
            return id;
        }

        public String getEmail() {
            return email;
        }

        public String getFirstName() {
            return first_name;
        }

        public String getLastName() {
            return last_name;
        }

        public String getAvatar() {
            return avatar;
        }

}

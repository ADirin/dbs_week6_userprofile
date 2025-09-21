public class Main {
    public static void main(String[] args) {
        UserDao userDao = new UserDao();
        ProfileDao profileDao = new ProfileDao();

        try {
            // Create a student
            Profile profile = new Profile("Amir", "amir@gmail.com", "12345");
            User user = new User("AMir");
            Profile profile2 = new Profile("Matti", "Matti@gmail.com", "12345");
            User user2 = new User("Matti");
            // Create courses

            // Add courses to student (bidirectional relationship)
            user.setProfile(profile);
            user2.setProfile(profile2);

            // Save student (cascades to courses)
            userDao.saveUser(user);
            System.out.println("User and Profile saved successfully!");

            userDao.saveUser(user2);
            System.out.println("User amd Profile saved successfully!");


            // Retrieve student with courses
            User retrievedUser = userDao.getUserById(user.getId());
            System.out.println("\nRetrieved User: " + retrievedUser);

            // Get courses for the student
            System.out.println("\nprofile for User");
            profileDao.getProfilesByUserId(user2.getId())
                    .forEach(profile1 -> System.out.println(" - " + profile));

            // Get all students
            System.out.println("\nAll users:");
            userDao.getAllUsers()
                    .forEach(s -> System.out.println(" - " + s.getName() + " "));

        } finally {
            userDao.close();
            profileDao.close();
        }
    }
 }


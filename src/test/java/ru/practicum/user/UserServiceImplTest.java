package ru.practicum.user;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import lombok.RequiredArgsConstructor;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

@Transactional
@SpringBootTest(
        properties = "jdbc.url=jdbc:postgresql://localhost:5432/test",
        webEnvironment = SpringBootTest.WebEnvironment.NONE)
@RequiredArgsConstructor(onConstructor_ = @Autowired)
class UserServiceImplTest {

    private final EntityManager em;
    private final UserService service;

    @Test
    void testSaveUser() {

        UserDto userDto = makeUserDto("some@email.com", "Пётр", "Иванов");

        service.saveUser(userDto);

        TypedQuery<User> query = em.createQuery("Select u from User u where u.email = :email", User.class);
        User user = query.setParameter("email", userDto.getEmail())
                .getSingleResult();

        assertThat(user.getId(), notNullValue());
        assertThat(user.getFirstName(), equalTo(userDto.getFirstName()));
        assertThat(user.getLastName(), equalTo(userDto.getLastName()));
        assertThat(user.getEmail(), equalTo(userDto.getEmail()));
        assertThat(user.getState(), equalTo(userDto.getState()));
        assertThat(user.getRegistrationDate(), notNullValue());
    }

    @Test
    void testGetAllUsers() {
        UserDto user1 = makeUserDto("test1@mail.ru", "testFirstName1", "testLastName1");
        UserDto user2 = makeUserDto("test2@mail.ru", "testFirstName2", "testLastName2");
        UserDto user3 = makeUserDto("test3@mail.ru", "testFirstName3", "testLastName3");

        service.saveUser(user1);
        service.saveUser(user2);
        service.saveUser(user3);

        List<UserDto> allUsers = service.getAllUsers();

        assertThat(allUsers,notNullValue());
        assertThat(allUsers.size(),equalTo(3));

        assertThat(allUsers, hasItem(allOf(
                hasProperty("email", equalTo("test1@mail.ru")),
                hasProperty("firstName", equalTo("testFirstName1")),
                hasProperty("lastName", equalTo("testLastName1"))

        )));

        assertThat(allUsers, hasItem(allOf(
                hasProperty("email", equalTo("test2@mail.ru")),
                hasProperty("firstName", equalTo("testFirstName2")),
                hasProperty("lastName", equalTo("testLastName2"))
        )));

        assertThat(allUsers, hasItem(allOf(
                hasProperty("email", equalTo("test3@mail.ru")),
                hasProperty("firstName", equalTo("testFirstName3")),
                hasProperty("lastName", equalTo("testLastName3"))
        )));




    }

    private UserDto makeUserDto(String email, String firstName, String lastName) {
        UserDto dto = new UserDto();
        dto.setEmail(email);
        dto.setFirstName(firstName);
        dto.setLastName(lastName);
        dto.setState(UserState.ACTIVE);

        return dto;
    }
}
  

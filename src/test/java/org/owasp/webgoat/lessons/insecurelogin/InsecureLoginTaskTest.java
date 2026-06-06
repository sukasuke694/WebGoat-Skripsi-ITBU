/*
 * SPDX-FileCopyrightText: Copyright © 2024 WebGoat authors
 * SPDX-License-Identifier: GPL-2.0-or-later
 */
package org.owasp.webgoat.lessons.insecurelogin;

import static org.hamcrest.CoreMatchers.is;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.owasp.webgoat.container.plugins.LessonTest;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

class InsecureLoginTaskTest extends LessonTest {

  @Test
  void correctCredentialsShouldSucceed() throws Exception {
    mockMvc
        .perform(
            MockMvcRequestBuilders.post("/InsecureLogin/task")
                .param("username", "CaptainJack")
                .param("password", "BlackPearl"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("lessonCompleted", is(true)));
  }

  @Test
  void wrongPasswordShouldFail() throws Exception {
    mockMvc
        .perform(
            MockMvcRequestBuilders.post("/InsecureLogin/task")
                .param("username", "CaptainJack")
                .param("password", "WrongPassword"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("lessonCompleted", is(false)));
  }

  @Test
  void wrongUsernameShouldFail() throws Exception {
    mockMvc
        .perform(
            MockMvcRequestBuilders.post("/InsecureLogin/task")
                .param("username", "WrongUser")
                .param("password", "BlackPearl"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("lessonCompleted", is(false)));
  }

  @Test
  void loginEndpointShouldReturnAccepted() throws Exception {
    mockMvc
        .perform(MockMvcRequestBuilders.post("/InsecureLogin/login"))
        .andExpect(status().isAccepted());
  }
}

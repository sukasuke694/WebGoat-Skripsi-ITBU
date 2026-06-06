/*
 * SPDX-FileCopyrightText: Copyright © 2024 WebGoat authors
 * SPDX-License-Identifier: GPL-2.0-or-later
 */
package org.owasp.webgoat.lessons.idor;

import static org.hamcrest.CoreMatchers.is;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.owasp.webgoat.container.plugins.LessonTest;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

class IDORLoginTest extends LessonTest {

  @Test
  void loginWithTomShouldSucceed() throws Exception {
    mockMvc
        .perform(
            MockMvcRequestBuilders.post("/IDOR/login")
                .param("username", "tom")
                .param("password", "cat"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("lessonCompleted", is(true)));
  }

  @Test
  void loginWithWrongPasswordShouldFail() throws Exception {
    mockMvc
        .perform(
            MockMvcRequestBuilders.post("/IDOR/login")
                .param("username", "tom")
                .param("password", "wrong"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("lessonCompleted", is(false)));
  }

  @Test
  void loginWithUnknownUserShouldFail() throws Exception {
    mockMvc
        .perform(
            MockMvcRequestBuilders.post("/IDOR/login")
                .param("username", "unknown")
                .param("password", "cat"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("lessonCompleted", is(false)));
  }

  @Test
  void loginWithBillShouldFail() throws Exception {
    mockMvc
        .perform(
            MockMvcRequestBuilders.post("/IDOR/login")
                .param("username", "bill")
                .param("password", "buffalo"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("lessonCompleted", is(false)));
  }
}

/*
 * SPDX-FileCopyrightText: Copyright © 2024 WebGoat authors
 * SPDX-License-Identifier: GPL-2.0-or-later
 */
package org.owasp.webgoat.lessons.logging;

import static org.hamcrest.CoreMatchers.is;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.owasp.webgoat.container.plugins.LessonTest;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

class LogBleedingTaskTest extends LessonTest {

  @Test
  void wrongPasswordShouldFail() throws Exception {
    mockMvc
        .perform(
            MockMvcRequestBuilders.post("/LogSpoofing/log-bleeding")
                .param("username", "Admin")
                .param("password", "wrongpassword"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("lessonCompleted", is(false)));
  }

  @Test
  void emptyCredentialsShouldFail() throws Exception {
    mockMvc
        .perform(
            MockMvcRequestBuilders.post("/LogSpoofing/log-bleeding")
                .param("username", "")
                .param("password", ""))
        .andExpect(status().isOk())
        .andExpect(jsonPath("lessonCompleted", is(false)));
  }

  @Test
  void wrongUsernameShouldFail() throws Exception {
    mockMvc
        .perform(
            MockMvcRequestBuilders.post("/LogSpoofing/log-bleeding")
                .param("username", "user")
                .param("password", "somepassword"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("lessonCompleted", is(false)));
  }
}

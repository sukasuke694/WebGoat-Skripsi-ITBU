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

class LogSpoofingTaskTest extends LessonTest {

  @Test
  void spoofedLogWithNewlineAndAdminShouldSucceed() throws Exception {
    mockMvc
        .perform(
            MockMvcRequestBuilders.post("/LogSpoofing/log-spoofing")
                .param("username", "john\nadmin logged in")
                .param("password", "password"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("lessonCompleted", is(true)));
  }

  @Test
  void usernameWithoutNewlineOrAdminShouldFail() throws Exception {
    mockMvc
        .perform(
            MockMvcRequestBuilders.post("/LogSpoofing/log-spoofing")
                .param("username", "john")
                .param("password", "password"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("lessonCompleted", is(false)));
  }

  @Test
  void emptyUsernameShouldFail() throws Exception {
    mockMvc
        .perform(
            MockMvcRequestBuilders.post("/LogSpoofing/log-spoofing")
                .param("username", "")
                .param("password", "password"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("lessonCompleted", is(false)));
  }

  @Test
  void usernameWithParagraphTagShouldFail() throws Exception {
    mockMvc
        .perform(
            MockMvcRequestBuilders.post("/LogSpoofing/log-spoofing")
                .param("username", "<p>admin</p>")
                .param("password", "password"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("lessonCompleted", is(false)));
  }
}

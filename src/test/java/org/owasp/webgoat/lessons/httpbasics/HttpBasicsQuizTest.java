/*
 * SPDX-FileCopyrightText: Copyright © 2024 WebGoat authors
 * SPDX-License-Identifier: GPL-2.0-or-later
 */
package org.owasp.webgoat.lessons.httpbasics;

import static org.hamcrest.CoreMatchers.is;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.owasp.webgoat.container.plugins.LessonTest;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

class HttpBasicsQuizTest extends LessonTest {

  @Test
  void correctAnswersShouldSucceed() throws Exception {
    mockMvc
        .perform(
            MockMvcRequestBuilders.post("/HttpBasics/attack2")
                .param("answer", "POST")
                .param("magic_answer", "42")
                .param("magic_num", "42"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("lessonCompleted", is(true)));
  }

  @Test
  void wrongHttpMethodShouldFail() throws Exception {
    mockMvc
        .perform(
            MockMvcRequestBuilders.post("/HttpBasics/attack2")
                .param("answer", "GET")
                .param("magic_answer", "42")
                .param("magic_num", "42"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("lessonCompleted", is(false)));
  }

  @Test
  void wrongMagicNumberShouldFail() throws Exception {
    mockMvc
        .perform(
            MockMvcRequestBuilders.post("/HttpBasics/attack2")
                .param("answer", "POST")
                .param("magic_answer", "42")
                .param("magic_num", "99"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("lessonCompleted", is(false)));
  }

  @Test
  void bothWrongShouldFail() throws Exception {
    mockMvc
        .perform(
            MockMvcRequestBuilders.post("/HttpBasics/attack2")
                .param("answer", "GET")
                .param("magic_answer", "42")
                .param("magic_num", "99"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("lessonCompleted", is(false)));
  }
}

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

class HttpBasicsLessonTest extends LessonTest {

  @Test
  void enteringNameShouldReturnReversed() throws Exception {
    mockMvc
        .perform(MockMvcRequestBuilders.post("/HttpBasics/attack1").param("person", "webgoat"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("lessonCompleted", is(true)));
  }

  @Test
  void emptyNameShouldFail() throws Exception {
    mockMvc
        .perform(MockMvcRequestBuilders.post("/HttpBasics/attack1").param("person", ""))
        .andExpect(status().isOk())
        .andExpect(jsonPath("lessonCompleted", is(false)));
  }

  @Test
  void blankNameShouldFail() throws Exception {
    mockMvc
        .perform(MockMvcRequestBuilders.post("/HttpBasics/attack1").param("person", "   "))
        .andExpect(status().isOk())
        .andExpect(jsonPath("lessonCompleted", is(false)));
  }
}

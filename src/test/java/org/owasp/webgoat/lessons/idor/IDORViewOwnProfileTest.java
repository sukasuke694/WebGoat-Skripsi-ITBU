/*
 * SPDX-FileCopyrightText: Copyright © 2024 WebGoat authors
 * SPDX-License-Identifier: GPL-2.0-or-later
 */
package org.owasp.webgoat.lessons.idor;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.hamcrest.CoreMatchers;
import org.junit.jupiter.api.Test;
import org.owasp.webgoat.container.plugins.LessonTest;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

class IDORViewOwnProfileTest extends LessonTest {

  @Test
  void viewProfileAfterLoginAsTomShouldReturnProfile() throws Exception {
    MvcResult loginResult =
        mockMvc
            .perform(
                MockMvcRequestBuilders.post("/IDOR/login")
                    .param("username", "tom")
                    .param("password", "cat"))
            .andExpect(status().isOk())
            .andReturn();

    MockHttpSession session = (MockHttpSession) loginResult.getRequest().getSession();

    mockMvc
        .perform(MockMvcRequestBuilders.get("/IDOR/own").session(session))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.name", CoreMatchers.is("Tom Cat")))
        .andExpect(jsonPath("$.color", CoreMatchers.is("yellow")))
        .andExpect(jsonPath("$.userId", CoreMatchers.is("2342384")));
  }

  @Test
  void viewProfileWithoutLoginShouldReturnEmpty() throws Exception {
    mockMvc
        .perform(MockMvcRequestBuilders.get("/IDOR/own"))
        .andExpect(status().isOk());
  }
}

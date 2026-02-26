///////////////////////////////////////////////////////////////////////////////////////////////
// checkstyle-openrewrite-recipes: Automatically fix Checkstyle violations with OpenRewrite.
// Copyright (C) 2025 The Checkstyle OpenRewrite Recipes Authors
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.
///////////////////////////////////////////////////////////////////////////////////////////////

/**
 * Represents a Checkstyle rule used in the auto-fix workflow.
 *
 * <p>This class encapsulates metadata about a Checkstyle check and serves
 * as a link between reported Checkstyle violations and the corresponding
 * OpenRewrite auto-fix recipes.</p>
 *
 * <p>It helps identify which Checkstyle rules are supported for automatic
 * fixes and provides the necessary context for applying those fixes.</p>
 */

package org.checkstyle.autofix;

public record CheckstyleCheck(
        CheckFullName checkName,
        String id
) {
}

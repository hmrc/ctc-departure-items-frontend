/*
 * Copyright 2024 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package pages.item

import controllers.item.routes
import models.{DeclarationTypeItemLevel, Index, Mode, UserAnswers}
import pages.QuestionPage
import pages.item.documents.AddAnotherDocumentPage
import pages.sections.ItemSection
import pages.sections.documents.DocumentsSection
import play.api.libs.json.JsPath
import play.api.mvc.Call

import scala.util.Try

case class DeclarationTypePage(itemIndex: Index) extends QuestionPage[DeclarationTypeItemLevel] {

  override def path: JsPath = ItemSection(itemIndex).path \ toString

  override def toString: String = "declarationType"

  override def route(userAnswers: UserAnswers, mode: Mode): Option[Call] =
    Some(routes.DeclarationTypeController.onPageLoad(userAnswers.lrn, mode, itemIndex))

  override def cleanup(value: Option[DeclarationTypeItemLevel], userAnswers: UserAnswers): Try[UserAnswers] =
    value match {
      case Some(_) =>
        userAnswers
          .remove(AddDocumentsYesNoPage(itemIndex))
          .flatMap(_.remove(InferredAddDocumentsYesNoPage(itemIndex)))
          .flatMap(_.remove(DocumentsSection(itemIndex)))
          .flatMap(_.remove(AddAnotherDocumentPage(itemIndex)))
      case _ =>
        super.cleanup(value, userAnswers)
    }

}

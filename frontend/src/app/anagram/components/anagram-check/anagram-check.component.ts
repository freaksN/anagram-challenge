import { ChangeDetectionStrategy, Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';

import { AnagramFacadeService } from '../../services';

@Component({
  selector: 'app-anagram-check',
  standalone: true,
  imports: [FormsModule],
  templateUrl: './anagram-check.component.html',
  styleUrl: './anagram-check.component.css',
  changeDetection: ChangeDetectionStrategy.OnPush
})
export class AnagramCheckComponent {
  private readonly anagramFacadeService = inject(AnagramFacadeService);

  firstText = '';
  secondText = '';

  readonly checkResult = this.anagramFacadeService.checkResult;

  submit(): void {
    this.anagramFacadeService.checkAnagram(this.firstText, this.secondText);
  }
}

import { ChangeDetectionStrategy, Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';

import { AnagramFacadeService } from '../../services';

@Component({
  selector: 'app-anagram-matches',
  standalone: true,
  imports: [FormsModule],
  templateUrl: './anagram-matches.component.html',
  styleUrl: './anagram-matches.component.css',
  changeDetection: ChangeDetectionStrategy.OnPush
})

export class AnagramMatchesComponent {
  private readonly anagramFacadeService = inject(AnagramFacadeService);

  lookupText = '';
  readonly matchesResult = this.anagramFacadeService.matchesResult;

  submit(): void {
    this.anagramFacadeService.findMatches(this.lookupText);
  }
}
